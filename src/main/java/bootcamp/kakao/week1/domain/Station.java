package bootcamp.kakao.week1.domain;

import java.util.List;

public enum Station {

    HOME("우리집"),
    CODING("코딩 테스트역"),
    INTERVIEW("면접 역"),
    WAIT("기다림 역"),
    KAKAO_BOOTCAMP("카카오 테크 부트캠프 역"),
    GOORM("구름 역"),
    KAKAO("카카오 역");

    private final String label;

    /// 생성자
    Station(String l) {
        this.label = l;
    }

    /// index로 Station 찾기
    public static Station fromIndex(int index) {
        Station[] stations = Station.values();
        if (index < 0 || index >= stations.length) {
            throw new IllegalArgumentException("잘못된 index: " + index);
        }
        return stations[index];
    }

    /// 전체 스테이션 가져오기
    public static List<Station> getAllStations() {
        return List.of(Station.values());
    }

    /// @Getter
    public String getLabel() {
        return label;
    }

}
