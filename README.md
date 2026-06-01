# Moneybook

Spring Boot, Thymeleaf, Tailwind CSS CDN 기반의 빠른 가계부 MVP 프로젝트입니다.

## 실행

```powershell
mvn spring-boot:run
```

브라우저에서 `http://localhost:8080`으로 접속합니다.

## 현재 포함된 기능

- 수입/지출 내역 등록
- 내역 목록 조회
- 총 수입, 총 지출, 잔액 요약
- H2 인메모리 데이터베이스
- Thymeleaf 화면
- Tailwind CSS CDN 기반 UI

## 다음 작업 후보

- 내역 수정/삭제
- 월별 필터
- 카테고리별 통계
- 로그인/회원별 데이터 분리
- 운영 DB 연결
