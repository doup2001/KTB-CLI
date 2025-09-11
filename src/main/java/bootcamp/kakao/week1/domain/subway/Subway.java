package bootcamp.kakao.week1.domain.subway;

import bootcamp.kakao.week1.domain.Station;
import bootcamp.kakao.week1.domain.Transportation;

import java.util.List;

/// 지하철 도메인
public class Subway extends Transportation{

    // 문이 열렸는지 체크
    boolean open;

    // 생성자
    public Subway(String name, List<Station> stationList, int currentIndex, int speed, boolean open) {
        super(name, stationList, currentIndex, speed);
        this.open = open;
    }

    /**
     * 운행 조건 저장하는 함수
     */
    public void stop() throws InterruptedException {

    }

}
