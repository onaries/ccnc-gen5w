package dev.ccnc.common;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Korean names for the labels a driver sees most: Home's app tiles and welcome-page cards, and Setup's menus
 * (issue #27). Applied only where text is drawn ({@link #t}), never to the strings ccNC stores or compares, so
 * keys, saved layouts and tab lookups stay English. Any other language, or a word not in the list, is left as is.
 * Wording follows the stock Korean Gen5W screens where they have one.
 */
public final class Lang {
    private Lang() {}

    private static final Map<String, String> KO = new HashMap<String, String>();
    static {
        String[][] w = {
                // Home: app tiles (Curated) and stock apps with an English-only label
                {"Phone Projection", "폰 프로젝션"}, {"Phone", "전화"}, {"Voice Memo", "음성 메모"},
                {"Weather", "날씨"}, {"Setup", "설정"}, {"Navigation", "내비게이션"}, {"Radio", "라디오"},
                {"Media", "미디어"}, {"Bluetooth Audio", "블루투스 오디오"}, {"USB Music", "USB 음악"},
                {"Climate", "공조"}, {"EV", "EV"}, {"Plug-in Hybrid", "플러그인 하이브리드"}, {"Bluelink", "블루링크"},
                {"Profile", "프로필"}, {"Sounds of Nature", "자연의 소리"}, {"HD Radio Data", "HD 라디오 데이터"},
                {"Rear Seat", "뒷좌석"}, {"Vehicle Settings", "차량 설정"}, {"Bluetooth Settings", "블루투스 설정"},
                {"Wi-Fi Settings", "Wi-Fi 설정"}, {"Display Settings", "화면 설정"}, {"Sound Settings", "사운드 설정"},
                {"General Settings", "일반 설정"}, {"Screen Theme", "화면 테마"}, {"Button Settings", "버튼 설정"},
                {"Bluelink Settings", "블루링크 설정"}, {"Edit Home Icons", "홈 아이콘 편집"}, {"Maintenance", "차량 관리"},
                {"Voice Dialer", "음성 다이얼"}, {"Dev Tools", "개발자 도구"}, {"MusicStreaming", "음악 스트리밍"},
                {"Music Streaming", "음악 스트리밍"},
                // Home: welcome-page cards and their chooser
                {"Phone & Now Playing", "전화 및 재생 정보"}, {"EV Battery", "EV 배터리"}, {"Battery", "배터리"},
                {"Left Card", "왼쪽 카드"}, {"Right Card", "오른쪽 카드"},
                {"Dynamic", "다이내믹"}, {"Trip", "주행 정보"}, {"Charging", "충전 중"}, {"Apps", "앱"},
                {"Choose what this card on the welcome page shows.", "웰컴 화면의 이 카드에 표시할 항목을 선택하세요."},
                // Weather: forecast, today and home widget display text
                {"Forecast", "예보"}, {"Today", "오늘"}, {"Now", "현재"},
                {"3 Hours Later", "3시간 후"}, {"6 Hours Later", "6시간 후"},
                {"No weather data yet", "날씨 정보 없음"}, {"H", "최고"}, {"L", "최저"},
                {"Clear", "맑음"}, {"Few Clouds", "구름 조금"}, {"Broken Clouds", "구름 많음"},
                {"Overcast", "흐림"}, {"Cloudy, Clearing Later", "흐린 뒤 맑음"},
                {"Clear, Cloudy Later", "맑은 뒤 흐림"}, {"Showers", "소나기"}, {"Rain", "비"},
                {"Rain, Clear Later", "비 온 뒤 맑음"}, {"Snow", "눈"}, {"Snow, Clear Later", "눈 온 뒤 맑음"},
                {"Sleet", "비 또는 눈"}, {"Sleet, Clear Later", "비 또는 눈 뒤 맑음"},
                {"Thunderstorms", "뇌우"}, {"Misty", "안개"},
                // Navigation: only display labels; search keywords and saved-place identifiers stay unchanged.
                {"Map", "지도"}, {"Search", "검색"}, {"Saved Places", "저장한 장소"}, {"Home", "집"}, {"Work", "직장"},
                {"Categories", "주변 시설"}, {"Not Set", "미설정"}, {"Not set", "미설정"},
                {"To %1$s", "목적지: %1$s"}, {"Guidance on", "경로 안내 중"}, {"Cancel Route", "경로 안내 취소"},
                {"Route Cancelled", "경로 안내를 취소했어요"}, {"Current Position", "현재 위치"},
                {"Navigation Menu", "내비게이션 메뉴"}, {"Map Settings", "지도 설정"},
                {"These open the navigation app's own screens", "순정 내비게이션 화면을 열어요"},
                {"The navigation app isn't available", "순정 내비게이션 앱을 열 수 없어요"},
                {"Home isn't set: hold a place and choose Set as Home", "집이 설정되지 않았어요. 장소를 길게 눌러 ‘집으로 설정’을 선택하세요."},
                {"Work isn't set: hold a place and choose Set as Work", "직장이 설정되지 않았어요. 장소를 길게 눌러 ‘직장으로 설정’을 선택하세요."},
                {"Hold a place and choose Set as Home", "장소를 길게 눌러 ‘집으로 설정’을 선택하세요."},
                {"Hold a place and choose Set as Work", "장소를 길게 눌러 ‘직장으로 설정’을 선택하세요."},
                {"Charging Station", "충전소"}, {"Charging Stations", "충전소"}, {"Find the Nearest", "가까운 곳 찾기"},
                {"Nearest One", "가장 가까운 충전소"}, {"Tap to Go", "눌러서 길 안내"}, {"Looking…", "찾는 중…"},
                {"No answer. Tap to try again.", "응답 없음. 눌러서 다시 시도하세요."},
                {"Gas Stations", "주유소"}, {"Parking", "주차장"}, {"Restaurants", "음식점"}, {"Coffee", "카페"},
                {"Hotels", "호텔"}, {"Hospitals", "병원"}, {"Pharmacies", "약국"}, {"Grocery Stores", "마트"},
                {"Banks & ATMs", "은행 및 ATM"}, {"Car Wash", "세차장"}, {"Dealers", "자동차 판매점"},
                {"Recent", "최근 목적지"}, {"Favorites", "즐겨찾기"}, {"Results", "검색 결과"},
                {"No recent destinations", "최근 목적지가 없어요"}, {"No favorites", "즐겨찾기가 없어요"},
                {"Name, Address or Coordinates", "장소 이름, 주소 또는 좌표"}, {"Go to These Coordinates", "이 좌표로 길 안내"},
                {"Search the map for “%1$s”", "지도에서 ‘%1$s’ 검색"}, {"Opens Gen5W NAVI Search", "순정 내비게이션 검색 열기"},
                {"This place has no position", "이 장소의 위치 정보가 없어요"}, {"Navigate", "길 안내"}, {"Show on Map", "지도에 표시"},
                {"Clear Home", "집 설정 해제"}, {"Clear Work", "직장 설정 해제"},
                {"Remove from Favorites", "즐겨찾기에서 삭제"}, {"Add to Favorites", "즐겨찾기에 추가"},
                {"Set as Home", "집으로 설정"}, {"Set as Work", "직장으로 설정"}, {"Remove from Recent", "최근 목적지에서 삭제"},
                {"Space", "띄어쓰기"}, {"Delete", "지우기"},
                // Setup: hub and Vehicle menus
                {"Vehicle", "차량"}, {"Driver Assistance", "운전자 보조"}, {"Drive Mode", "주행 모드"},
                {"Cluster", "클러스터"}, {"Seat", "시트"}, {"Lights", "라이트"}, {"Door", "도어"},
                {"Convenience", "편의 기능"}, {"Display", "화면"}, {"Sound", "사운드"}, {"General", "일반"},
                {"Bluetooth", "블루투스"}, {"Wi-Fi", "Wi-Fi"}, {"Appearance", "화면 스타일"}, {"Theme", "테마"},
                {"Buttons", "버튼"}, {"Voice Recognition", "음성 인식"}, {"Device Connections", "기기 연결"},
                {"Data Network", "데이터 네트워크"}, {"User Profile", "사용자 프로필"}, {"Date and Time", "날짜 및 시간"},
                {"Language", "언어"}, {"Keyboard", "키보드"}, {"Units", "단위"}, {"Screen Saver", "화면 보호기"},
                {"ccNC System Changes", "ccNC 시스템 변경"}, {"Home Screen", "홈 화면"}, {"Fonts", "글꼴"},
                {"Max. % Charge", "최대 충전량"}, {"Charging Current", "충전 전류"},
                {"Battery Conditioning Mode", "배터리 컨디셔닝 모드"}, {"Utility Mode", "유틸리티 모드"},
                {"Smart Regeneration System", "스마트 회생 시스템"},
        };
        for (String[] p : w) KO.put(p[0], p[1]);
    }

    /** True when the unit is set to Korean. */
    public static boolean korean() { return "ko".equals(Locale.getDefault().getLanguage()); }

    /** {@code en} as the driver should read it: the Korean name when the unit is in Korean and there is one. */
    public static String t(String en) {
        String ko = korean() ? koreanLabel(en) : null;
        return ko == null ? en : ko;
    }

    /** The original Korean label, or null if the caller needs a fallback. */
    public static String koreanLabel(String en) {
        if (en == null) return null;
        String k = KO.get(en);
        if (k != null) return k;
        if (en.endsWith(" (stock)")) {   // "Radio (stock)": the stock app beside the ccNC one
            String b = KO.get(en.substring(0, en.length() - 8));
            if (b != null) return b + " (기본)";
        }
        return null;
    }
}
