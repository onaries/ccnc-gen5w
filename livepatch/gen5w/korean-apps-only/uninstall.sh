#!/system/bin/sh
# NEMESIS stages a replacement before running the old preuninstall hook.
if [ -f /data/local/tmp/nemesis/stage/ccnc.gen5w.ko.nq5/NEMESIS.data ]; then
    echo 'In-place updates are not supported by this fresh-install package.'
    exit 1
fi
[ -f .installed-by-this-package ] || { echo 'No completed install recorded; no apps removed.'; exit 1; }
apps='home navi profile voicememo radio phone weather media climate settings'
for app in $apps; do
    pm uninstall "dev.ccnc.$app"
done
packages=$(pm list packages) || exit 1
case "$packages" in *package:*) ;; *) exit 1 ;; esac
for app in $apps; do
    case "
$packages
" in
        *"
package:dev.ccnc.$app
"*|*"
package:dev.ccnc.$app"?"
"*) exit 1 ;;
    esac
done
exit 0
