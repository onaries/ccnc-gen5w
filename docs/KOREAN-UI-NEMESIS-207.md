# ccNC Gen5W v2.0.7 한글 NEMESIS 패키지

## NQ5 비플러그인 차량용

`dist/korean-ui-207-nq5/ccnc.gen5w.ko.nq5-2.0.7-nemesis.zip`은 해당 NQ5용 USB ZIP입니다. ccNC EV와 Plug-in Hybrid APK를 빼서 앱 10개만 설치합니다. 홈의 배터리 카드 선택과 ccNC 설정의 전기차 전용 항목도 제외합니다. 홈·설정·음량 팝업 한글화와 나머지 카드 스타일은 유지합니다. 커넥티드카 메뉴는 `Kia Connect`로 표시하며, 기존 아이콘과 연동 코드, 순정 화면은 변경하지 않습니다.

이 ZIP을 FAT32 USB 루트에 풀고 내부 ZIP은 그대로 둡니다. NEMESIS Manager → **Package Store**에서 `ccNC Gen5W 2.0.7 Korean (NQ5)`를 확인합니다. 패키지 ID는 `ccnc.gen5w.ko.nq5`이며 앞서 만든 12개 앱판이나 공식 ccNC의 업데이트가 아닙니다. 기존 ccNC 앱이 있으면 설치를 중단합니다. NEMESIS 1.17.1 이상, 서명 제한, 실차 미검증 조건은 아래와 같습니다.

Android 4.4 에뮬레이터에서 홈 카드 선택과 설정 화면을 확인했습니다. 캡처는 ZIP과 같은 디렉터리에 있습니다.

### 로컬 빌드

[기본 빌드 안내](../BUILDING.md)의 SDK와 JDK를 준비합니다. 이 빌드에 사용한 [공식 v2.0.7 NEMESIS 패키지](https://github.com/JacobPantuso/ccnc-gen5w/releases/tag/v2.0.7)는 릴리스의 `SHA256SUMS`로 검증했습니다. 홈·설정의 원본 자산과 서명 키는 이 브랜치에 포함하지 않습니다.

- 공식 홈 APK의 `assets/ccnc`와 `assets/fonts/`를 각각 `ccnc-common/assets/ccnc`와 `ccnc-common/fonts/`에 놓습니다. 설정 APK의 `assets/ccnc`를 `ccnc-common/assets-da/ccnc`에 놓습니다.
- 공식 설정 APK의 `assets/tree.tsv`를 `ccnc-settings/src/main/assets/`에 놓습니다. 공식 홈 APK의 `assets/call/`, `assets/store-roots.pem`, `res/raw/`를 홈 소스의 대응 경로에 놓고 `assets/themevideo/patch.jar`는 `ccnc-welcome/build/patch.jar`에 놓습니다.
- 나눔고딕 Regular·Bold와 SIL OFL 고지를 `ccnc-common/fonts/ko/`에 놓습니다. 파일 이름은 `NanumGothic.ttf`와 `NanumGothicBold.ttf`입니다.
- 로컬 테스트 키로 `TARGET_SDK=19`를 지정해 `bash ccnc-home/build.sh`, `bash ccnc-settings/build.sh`를 실행합니다. `PREVIEW`와 `DEBUGGABLE` 옵션은 설정하지 않습니다.
- 아래 템플릿에 홈·설정 결과와 공식 v2.0.7의 나머지 8개 APK를 배치합니다. 내부 ZIP의 루트에는 `NEMESIS.data`가 있어야 하며, USB ZIP의 루트에는 `USB.data`를 `NEMESIS.data`로 복사하고 `packages/`에 내부 ZIP을 넣습니다.

## 기존 12개 앱판

`dist/korean-ui-207-nemesis/`에 NEMESIS Manager용 내부 패키지 ZIP과 FAT32 USB용 바깥 ZIP이 있습니다. 이전 수동 설치 ZIP과 달리 총 12개 앱이 들어 있습니다. 홈과 설정은 v2.0.7 소스를 한글화해 다시 빌드했고, 나머지 10개 APK는 공식 v2.0.7 릴리스와 바이트 단위로 같습니다. 한국어 환경에서는 ccNC 음량 팝업이 미디어, 길안내, 통화, 벨소리, 음성으로 표시됩니다. 차량에서 제공하는 별도 문구나 순정 팝업은 바꾸지 않습니다.

## USB에서 NEMESIS Manager로 확인

1. 차량을 정차한 상태에서 NEMESIS 1.17.1 이상과 **My Packages**의 설치 상태를 확인합니다. 이 패키지는 공식 ccNC의 서명과 다르므로 기존 ccNC의 업데이트가 아닙니다. 이미 ccNC가 설치되어 있다면 제거하거나 덮어쓰지 마세요.
2. `ccnc.gen5w.ko.apps-2.0.7-nemesis.zip`만 FAT32 USB 루트에 풉니다. 루트의 `NEMESIS.data`와 `packages/` 아래의 내부 ZIP이 보여야 합니다. 내부 ZIP은 풀지 않습니다.
3. NEMESIS Manager **Package Store**에서 `ccNC Gen5W 2.0.7 Korean (Apps Only)`를 확인합니다. `full`로 표시되지 않거나 APK 서명 오류가 발생하면 중단하세요. 패키지 호환 표시는 실차 동작을 보증하지 않습니다.

이 패키지는 Android Package Manager에 일반 설치를 요청하며 기존 ccNC APK가 발견되면 중단합니다. 헤드유닛이 서명을 허용하지 않으면 설치할 수 없습니다. 이 패키지 자체의 인플레이스 업데이트도 지원하지 않습니다. 별도의 LivePatch, OEM 서명 정책 변경, 순정 홈 지정 또는 Korea Projection 변경을 포함하지 않습니다. 단, APK에는 원본 ccNC의 런타임 연동이 남아 있으므로 앱 실행 시 차량 팝업이나 버튼에 영향을 주지 않는다는 보장은 없습니다. 한국형 NQ5 실차의 설치, 물리 볼륨 노브 이벤트, 원상복구는 미검증입니다.

일부 순정 Gen5W 펌웨어의 서명 정책은 기존 APK가 없는 경우에도 정상 부팅 상태에서 이 패키지를 거부할 수 있습니다. ZIP 구조가 올바르더라도 그 펌웨어에서는 설치 가능한 빌드가 아닙니다. 설치가 중간에 실패하면 이번 시도에서 추가한 APK만 제거합니다. 설치 훅이 끝난 뒤 NEMESIS 측 파일 복사가 실패하는 경우에는 패키지 등록 없이 APK가 남을 수 있으므로, 오류가 발생하면 재시도하지 말고 설치 상태를 먼저 확인하세요.

`livepatch/gen5w/korean-apps-only/`는 현재 NQ5용 10개 앱판을 작성하는 템플릿입니다. 이 디렉터리 자체를 압축하지 마세요. 실제 ZIP에는 설치·제거 훅을 `scripts/`에, 홈 실행기를 `bin/`에, APK를 `files/apks/`에 배치합니다.
