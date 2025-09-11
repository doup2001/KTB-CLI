package bootcamp.kakao.week1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/// 부모 클래스
public class Transportation {

    // 이름 컬럼
    private String name;

    // 정차하는 역 목록
    List<Station> stationList = new ArrayList<>();

    // 현재 역의 인덱스
    private int currentIndex;

    // 이동 속도
    private int speed;

    // 탑승여부
    private boolean isBoard;










    /// 생성자
    public Transportation(String name, List<Station> stationList, int currentIndex, int speed) {
        this.name = name;
        this.stationList = stationList;
        this.currentIndex = currentIndex;
        this.speed = speed;
    }










    /**
     * 출발하는 함수
     */
    public void drive(){
        System.out.println("[" + getName() + "] " + Station.fromIndex(currentIndex).getName() + "에서 출발합니다.");
    }

    /**
     * 도착하는 함수
     */
    public void arrive(){
        System.out.println("[" + getName() + "] " + Station.fromIndex(currentIndex).getName() + "에 도착하였습니다.");
    }

    /**
     * 유저가 내릴 건지 물어보는 함수
     */
    public boolean askWalkOut() {
        System.out.println("[" + getName() + "] " + Station.fromIndex(currentIndex).getName() + "에서 하차하시겠습니까 ?");

        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();

        /// 입력 값을 다 소문자로 변환 후 체크
        String lowerCase = line.toLowerCase();
        if (lowerCase.equals("y") || lowerCase.equals("yes")) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * 유저가 탑승하는 함수
     */
    public void walkIn() {

        isBoard = true;
        System.out.println("[" + getName() + "] 의 교통수단에 탑승했습니다.");
    }

    /**
     * 유저가 내리는 함수
     */
    public void walkOut(){

        isBoard = false;

        /// 카부캠에서 내린다면?
        boolean equals = Station.fromIndex(currentIndex).equals(Station.fromIndex(4));

        /// 도착 여부 메세지 변경
        if (equals) {
            System.out.println("[" + getName() + "] " + "카카오 테크 부트캠프역에서 정확하게 내렸습니다. ✨");
        } else {
            System.out.println("[" + getName() + "] 아쉽게도 " + Station.fromIndex(currentIndex).getName() + "에서 내립니다. 😭");
        }
    }

    /**
     * 인덱스를 바탕으로 다음 역으로 이동하는 함수
     */
    public void moveNext() throws InterruptedException {
        System.out.println("[" + getName() + "] " + "... 이동중입니다....");
        Thread.sleep(getSpeed());
        currentIndex++;
    }

    /**
     * 현재 역이 어디인지 소개하는 함수
     */
    public void announce(){

        /// 역 정보 추출하기
        Station station = Station.fromIndex(currentIndex);

        /// 마지막 역이라면 종점 메시지
        if (station.equals(Station.fromIndex(6))) {
            System.out.println("[" + getName() + "] 이번 정류장은 "
                    + station.getName() + "입니다. 이번이 종점입니다.");
        } else {
            /// 마지막 역이 아니면 다음 역 출력
            Station nextStation = Station.fromIndex(currentIndex + 1);
            System.out.println("[" + getName() + "] 이번 정류장은 "
                    + station.getName() + "입니다. 다음 정류장은 "
                    + nextStation.getName());
        }

    }

    /**
     * 문이 열리는 함수
     */
    public void open() {
        System.out.println("[" + getName() + "] " + "문이 열렸습니다.");
    }

    /**
     * 문이 닫히는 함수
     */
    public void close() throws InterruptedException {
        Thread.sleep(5000);
        System.out.println("[" + getName() + "] " + "문이 닫힙니다.");
    }










    /// 가져오는 Getter
    public String getName() {

        String isBoarding = isBoard ? "✨탑승중 ✨" : "";
        return isBoarding + name;
    }

    public List<Station> getStationList() {
        return stationList;
    }

    public int getCurrentIndex() {
        return currentIndex;
    }

    public int getSpeed() {
        int base = 1000;
        return base / speed;
    }

    public boolean isBoard() {
        return isBoard;
    }

}
