package bootcamp.kakao.week1.domain.subway;

import bootcamp.kakao.week1.domain.Station;

import java.util.List;

/// 라이언-선은 지하철에서 모든 역에 정차한다.
public class RyanLine extends Subway{


    /// 생성자
    public RyanLine(String name, List<Station> stationList, int currentIndex, int speed, boolean open) {
        super(name, stationList, currentIndex, speed, open);
    }

    /// 운행조건 함수
    @Override
    public void stop() {

    }
}
