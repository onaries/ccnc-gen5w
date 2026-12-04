#!/system/bin/sh
set -f
# A separate package must not take ownership of existing dev.ccnc.* apps.
packages=$(pm list packages) || exit 1
case "$packages" in *package:*) ;; *) echo 'Android package list unavailable'; exit 1 ;; esac
apps='settings climate media weather phone radio voicememo profile navi home'
# Match the line with either LF or CRLF (or conservatively one extra character).
for app in $apps ev phev; do
    case "
$packages
" in
        *"
package:dev.ccnc.$app
"*|*"
package:dev.ccnc.$app"?"
"*) echo "Already installed: dev.ccnc.$app. No apps were changed."; exit 1 ;;
    esac
done

added=''
staging=/data/local/tmp/ccnc-ko-install.$$
mkdir "$staging" || exit 1
umask 077
finish() {
    for app in $added; do
        result=$(pm uninstall "dev.ccnc.$app")
        case "$result" in *Success*) ;; *) echo "Rollback could not confirm removal of dev.ccnc.$app: $result" ;; esac
    done
    rm -f "$staging/app.apk"
    rmdir "$staging"
}
trap finish EXIT
trap 'exit 1' HUP INT TERM
chmod 755 "$staging" || exit 1
for app in $apps; do
    cp "files/apks/$app.apk" "$staging/app.apk" && chmod 644 "$staging/app.apk" || exit 1
    result=$(pm install "$staging/app.apk")
    echo "$app: $result"
    case "
$result
" in
        *"
Success
"*|*"
Success"?"
"*) added="$app $added" ;;
        *) echo 'Package Manager refused the app. Rolling back apps added by this attempt.'; exit 1 ;;
    esac
done
: > .installed-by-this-package || exit 1
added=''
exit 0
