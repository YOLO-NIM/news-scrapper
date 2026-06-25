package oop.search.domain;

// Value Object
// Immutable -> Java '변화' -> Heap 메모리의 변화를 통해 대부분 감지
// 가본 자바자체는 불변객체로 만드는 과장을 거쳐야함 -> Record는 원래 immutable하고 setter X. 멤버변수를 한번 생성자로 만들면 수정 X.
// 1. 불러오는 API를 바탕 <<<
// 2. 개념적 설계
public record NewsResult(
        String title,
        String description,
        String url,
        String pubData
        // original url은 생략
) {
    public static void main(String[] args) {
        NewsResult result = new NewsResult(
                "환율 1600원 되나?",
                "현재 1550원 간당간당하고 혹시 달러로 구독 중이면 조심하세요",
                "https://naver.com",
                "2026.12.32");
        System.out.println("result = " + result);
        System.out.println("result.title = " + result.title);
        //    result.title = "2000원 되나?"; // 막혀있다
    }
}
