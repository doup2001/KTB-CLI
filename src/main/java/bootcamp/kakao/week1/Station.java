package bootcamp.kakao.week1;

import java.util.*;
import java.util.concurrent.locks.ReentrantLock;

public class Station {

    // 역 이름
    private String name;

    // 역 순서
    private int order;

    // 락
    private ReentrantLock lock = new ReentrantLock();

    // 초기화로 역 한번에 생성
    private static final List<Station> stations = List.of(
            new Station("우리집 역", 0),
            new Station("코딩 테스트 역", 1),
            new Station("면접 역", 2),
            new Station("기다림 역", 3),
            new Station("카카오 테크 부트캠프 역", 4),
            new Station("구름 역", 5),
            new Station("카카오 역", 6)
    );

    /// 생성자
    public Station(String name, int order) {
        this.name = name;
        this.order = order;
    }


    /// 모든 역 내보기
    public static List<Station> getAllStations() {
        return stations;
    }

    /// 해당 리스트의 인덱스를 바탕으로 가져오기
    public static Station fromIndex(int order) {
        return stations.get(order);
    }


    /// @Getter
    public String getName() {
        return name;
    }

    public int getOrder() {
        return order;
    }

    public ReentrantLock getLock() {
        return lock;
    }
}
