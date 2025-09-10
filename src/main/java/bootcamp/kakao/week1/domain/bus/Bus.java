package bootcamp.kakao.week1.domain.bus;

import bootcamp.kakao.week1.domain.Station;
import bootcamp.kakao.week1.domain.Transportation;

import java.util.List;

/// 버스 도메인
public abstract class Bus extends Transportation {

    // 벨을 눌렀는지 체크하는 컬럼
    boolean bell;


    /// 새로운 변수 포함한 생성자
    public Bus(String name, List<Station> stationList, int currentIndex, int speed, boolean bell) {
        super(name, stationList, currentIndex, speed);
        this.bell = bell;
    }

    /**
     * 벨을 누르는 함수
     */
    public void pressBell(){
        /// 벨을 누르면 반대의 상태
        bell = !bell;
    }

    /**
     * 벨의 여부 및 운행 조건 저장하는 함수
     * @param bell  벨
     */
    public abstract void stop(boolean bell);



}
