package bootcamp.kakao.week1;

import bootcamp.kakao.week1.domain.bus.CityBus;
import bootcamp.kakao.week1.domain.bus.IntercityBus;
import bootcamp.kakao.week1.domain.subway.ChoonsikLine;
import bootcamp.kakao.week1.domain.subway.RyanLine;

import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) {

        /// 시작
        int choice = choice();

        /// 쓰레드 시작 메서드
        startThread(choice);

    }

    private static void startThread(int choice) {
        /// 4개의 쓰레드풀 생성
        ExecutorService executorService = Executors.newFixedThreadPool(4);

        /// 4개의 쓰레드 생성
        CityBus cityBus = new CityBus();
        IntercityBus interCity = new IntercityBus();
        RyanLine ryanLine = new RyanLine();
        ChoonsikLine choonsikLine = new ChoonsikLine();

        /// 쓰레드풀에서 작동한다.
        executorService.execute(cityBus);
        executorService.execute(interCity);
        executorService.execute(ryanLine);
        executorService.execute(choonsikLine);

        switch (choice) {
            case 1: cityBus.walkIn(); break;
            case 2: interCity.walkIn(); break;
            case 3: ryanLine.walkIn(); break;
            case 4: choonsikLine.walkIn(); break;
            default:
                System.out.println("잘못된 번호를 입력하여 탑승하지 못했습니다.");
                break;
        }

        /// 최종적으로 마무리
        executorService.shutdown();
    }

    /**
     * 스캐너를 통해서 어떤 교통수단을 탑승할 것인지 확인합니다.
     * @return  고른 결과
     */
    private static int choice() {

        /// 어떤 것을 선택할지
        System.out.println("================================");
        System.out.println("david(이도연)/클라우드의 교통 시뮬레이터");
        System.out.println("================================\n");
        System.out.println("** 카테부역까지 탑승할 교통수단을 선택하세요 **");
        System.out.println("1. 버스 - 시내버스");
        System.out.println("2. 버스 - 시외버스");
        System.out.println("3. 지하철 - 라이언호선");
        System.out.println("4. 지하철 - 춘식호선\n");
        System.out.println("================================");

        /// 값 입력
        Scanner sc = new Scanner(System.in);
        int choice = sc.nextInt();

        /// 출력
        System.out.println("선택한 번호는 : " + choice);

        return choice;
    }

}
