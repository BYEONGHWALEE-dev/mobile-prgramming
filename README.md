# 5주차 실습: 기본 위젯 다루기

기본 위젯 예제 3-1부터 3-6까지를 한 Android 프로젝트로 구성했습니다. 모듈마다 `Empty Views Activity`와 같은 화면(`activity_main.xml`)과 액티비티(`MainActivity.kt`)가 있습니다!

Android Studio에서 이 폴더를 열면 됩니다. 예제마다 프로젝트를 따로 만들 필요는 없는 것 같습니다!

## 실행 방법

1. Android Studio에서 이 저장소 루트를 Open합니다.
2. Gradle Sync가 끝날 때까지 기다립니다.
3. 상단 실행 구성에서 확인할 모듈을 선택합니다.
4. 에뮬레이터 또는 실제 기기에서 Run합니다.

## 모듈별 결과

| 모듈 | 예제 | 확인할 내용 |
| --- | --- | --- |
| `example31` | 3-1 XML로 텍스트 뷰의 색상, 글꼴, 크기 변경 | `Hello World!`가 색상 `#03A9F4`, 글꼴 serif, 크기 `50dp`로 표시됩니다. 레이아웃만 수정했고 Kotlin 코드는 화면을 붙이는 역할만 합니다. |
| `example32` | 3-2 메서드로 텍스트 뷰의 색상, 글꼴, 크기 변경 | 같은 `Hello World!` 화면입니다. `setText()`, `setTextColor()`, `setTypeface()`, `setTextSize()`로 바꿉니다. |
| `example33` | 3-3 버튼을 클릭하여 두 수의 합 출력 | 화면에 `200 + 300`이 있고, `두 수의 합은?` 버튼을 누르면 토스트로 `합계: 500`이 나옵니다. |
| `example34` | 3-4 에디트 텍스트 입력 형식 | 성명, 비밀번호, 이메일, 생년월일, 연락처의 `inputType`이 다릅니다. `결과보기`를 누르면 입력값을 텍스트 뷰에 모아 보여 줍니다. |
| `example35` | 3-5 이미지 뷰로 다음 이미지 넘기기 | `다음보기`를 누를 때마다 이미지가 바뀝니다. 마지막 이미지 다음에는 첫 이미지로 돌아갑니다. |
| `example36` | 3-6 이미지 버튼으로 화면 이미지 넘기기 | 3-5와 같은 이미지 넘기기입니다. 버튼은 `res/drawable/states.xml`의 기본, 선택, 누름 이미지로 바뀝니다. |

각 모듈의 화면은 `src/main/res/layout/activity_main.xml`, Kotlin 코드는 `src/main/java/com/ssu/week05/` 아래 `MainActivity.kt`에 있습니다.

## 예제 3-6에서 보이는 파일

이미지 버튼 상태는 실습 안내의 `states.xml`로 두었습니다.

- `res/drawable/button.png`: 기본 상태
- `res/drawable/button2.png`: 선택된 상태
- `res/drawable/button3.png`: 누른 상태
- `res/drawable/states.xml`: 상태에 따라 위 이미지를 고르는 selector

# 6주차 실습: 레이아웃 다루기

교수님 예제 저장소 [tommyjade4ssu/mp2602](https://github.com/tommyjade4ssu/mp2602)의 `mp0401`~`mp0404`를 가져왔습니다. 실행 방법은 5주차와 같고, 실행 구성에서 `example41`~`example44`를 고르면 됩니다.

Kotlin 코드는 `src/main/java/com/ssu/week06/` 아래에 있습니다.

| 모듈 | 예제 | 확인할 내용 |
| --- | --- | --- |
| `example41` | 4-1 제약 레이아웃을 적용하여 주사위 숫자 연산하기 | 주사위 두 개의 합을 입력하고 `결과보기`를 누르면 `맞았습니다.`/`틀렸습니다.`가 토스트로 나옵니다. `섞기`를 누르면 주사위를 다시 굴립니다. 입력칸은 숫자 키패드가 뜹니다. |
| `example42` | 4-2 선형 레이아웃을 적용하여 비교 연산 맞히기 | 왼쪽 고양이가 더 적으므로 `<` 버튼이 정답입니다. 다른 버튼은 `틀렸습니다`가 나옵니다. |
| `example43` | 4-3 프레임 레이아웃을 적용하여 캐릭터 꾸미기 | 왕관·목걸이·드레스를 누르면 FrameLayout에 겹친 캐릭터에 입혀집니다. `다시하기`를 누르면 처음 모습으로 돌아갑니다. |
| `example44` | 4-4 테이블 레이아웃을 적용하여 그림 개수 세기 | 거북이 `2`, 물고기 `5`를 넣고 `결과보기`를 누르면 `맞았습니다.`가 나옵니다. |

## 6주차 원본에서 바꾼 부분

- 4-1, 4-4: 입력칸에 `inputType="number"`를 넣어 숫자 키패드가 뜨게 했습니다.
- 4-3: 버튼 글자를 실습 안내와 같은 `다시하기`로 바꿨습니다(원본은 `Reset`).
- 4-4: 원본은 `toInt()`라 빈칸으로 `결과보기`를 누르면 앱이 종료됩니다. `toIntOrNull()`로 바꾸고 4-1처럼 `숫자를 입력하세요.`를 보여 줍니다.

# 7주차 실습: 이벤트 처리 다루기

교수님 예제 저장소 [tommyjade4ssu/mp2602](https://github.com/tommyjade4ssu/mp2602)의 `mp0501`~`mp0505`를 가져왔습니다. 실행 방법은 5주차와 같고, 실행 구성에서 `example51`~`example55`를 고르면 됩니다.

Kotlin 코드는 `src/main/java/com/ssu/week07/` 아래에 있습니다.

| 모듈 | 예제 | 확인할 내용 |
| --- | --- | --- |
| `example51` | 5-1 버튼 클릭 이벤트로 그림 퀴즈 만들기 | 아래 그림 4개 중 하나를 누르면 위 문제 칸에 그 그림이 보이고 토스트가 나옵니다. 2번이 `맞았습니다`, 나머지는 `틀렸습니다`입니다. 버튼마다 람다, `View.OnClickListener {}`, `object : View.OnClickListener` 방식으로 리스너를 달았습니다. |
| `example52` | 5-2 체크박스로 소방관 용품 찾기 퀴즈 만들기 | 체크박스를 켜면 고른 물건 이름이 토스트로 나옵니다. 소방차와 장갑을 고르고 `결과보기`를 누르면 `맞았습니다`가 나오고 버튼이 `재시작하기`로 바뀝니다. 다시 누르면 처음 상태로 돌아갑니다. |
| `example53` | 5-3 라디오 버튼으로 동물 그림자 찾기 퀴즈 만들기 | 그림자 4개 중 2번을 고르면 `맞았습니다.`, 나머지는 `틀렸습니다.`가 토스트로 나옵니다. |
| `example54` | 5-4 토글 버튼으로 화면 속 조명 켜고 끄기 | 토글 버튼을 누를 때마다 조명 3개와 방 배경, 버튼 그림이 켜짐/꺼짐으로 바뀝니다. |
| `example55` | 5-5 스위치로 고양이와 조명 조작하기 | `고양이` 스위치를 켜면 창문에 고양이가 나타나고, 끄면 사라집니다. `라이트` 스위치를 켜면 조명이 켜지고 화면이 밝아집니다. |

## 7주차 원본에서 바꾼 부분

- 5-2: `결과보기` 버튼의 `android:onClick="onClickChoice"`를 지웠습니다. 액티비티에 그 메서드가 없고, 클릭은 코드의 `setOnClickListener`가 처리합니다.
- 5-4: 원본의 `textOn='""'`, `textOff='""'`는 빈 문자열이 아니라 따옴표 두 개가 글자로 들어가 버튼 위에 `""`가 보입니다. 빈 값으로 바꿨습니다.
- 5-5: 원본은 고양이가 처음부터 보이고 스위치를 켜면 사라져, 실습 안내("ON이면 고양이가 나타남")와 반대였습니다. 처음에는 숨겨 두고 켜면 나타나게 바꿨습니다.

# 8주차 실습: 액티비티 전환 다루기

교수님 예제 저장소 [tommyjade4ssu/mp2602](https://github.com/tommyjade4ssu/mp2602)의 `mp0601`~`mp0605`를 가져와 TODO를 채웠습니다. 실행 방법은 5주차와 같고, 실행 구성에서 `example61`~`example65`를 고르면 됩니다.

Kotlin 코드는 `src/main/java/com/ssu/week08/` 아래에 있습니다.

| 모듈 | 예제 | 확인할 내용 |
| --- | --- | --- |
| `example61` | 6-1 명시적 인텐트로 스플래시 화면 만들기 | 스플래시 화면이 2초 뒤 `LoginActivity`로 넘어갑니다. 아이디·비밀번호를 넣고 `로그인`을 누르면 토스트로 입력값이 나옵니다. `LoginActivity.kt`는 원본에 없어 새로 작성했습니다. |
| `example62` | 6-2 명시적 인텐트로 틀린 그림 찾기 퀴즈 | 고양이/강아지를 고르고 `시작하기`를 누르면 `putExtra("image", 1 or 2)`로 선택이 넘어갑니다. 틀린 곳을 누르면 `맞았습니다`, 5개를 다 찾으면 `5개 모두 선택했습니다.`가 나옵니다. |
| `example63` | 6-3 명시적 인텐트로 모양 퀴즈 | CIRCLE/SQUARE를 고르고 그림을 3개까지 체크한 뒤 `결과보기`를 누르면, `registerForActivityResult`로 선택 배열(`"result"`)을 돌려받아 첫 화면에 그림과 정답 여부를 보여 줍니다. |
| `example64` | 6-4 암시적 인텐트로 웹 페이지 이동 | URL을 넣고 `웹페이지보기`를 누르면 `ACTION_VIEW` 인텐트로 브라우저가 열립니다. `https://www.naver.com`처럼 `https://`까지 입력해야 합니다. |
| `example65` | 6-5 인텐트 필터로 이메일 보내기 | 받는 사람·제목·내용을 넣고 `메일보내기`를 누르면 앱 선택 창이 뜨고, 메일 앱에 값이 채워집니다. 에뮬레이터에서는 Gmail 계정 로그인이 필요합니다. |

## 예제 6-5 Manifest 수정

원본은 LAUNCHER 필터 안에 `<category android:name="android.intent.action.SEND"/>`가 들어 있었습니다. `SEND`는 action이고, LAUNCHER 필터에 `data`가 섞이면 런처 인텐트와도 맞지 않아 필터를 둘로 나눴습니다. 그래서 앱 선택 창에 `example65` 자신도 함께 보입니다.

# 9주차 실습: 메뉴와 앱 바 다루기

교수님 예제 저장소 [tommyjade4ssu/mp2602](https://github.com/tommyjade4ssu/mp2602)의 `develop` 브랜치에 있는 `mp0701`~`mp0705`를 가져왔습니다. 실행 방법은 5주차와 같고, 실행 구성에서 `example71`~`example75`를 고르면 됩니다.

Kotlin 코드는 `src/main/java/com/ssu/week09/` 아래에 있습니다.

| 모듈 | 예제 | 확인할 내용 |
| --- | --- | --- |
| `example71` | 7-1 옵션 메뉴 | 액션바 오른쪽 `⋮`에서 더하기·빼기·곱하기·나머지구하기를 고르면 새 문제가 나옵니다. 가려진 숫자를 보기 버튼 3개 중에서 고르면 `맞았습니다/틀렸습니다` 토스트가 뜹니다. |
| `example72` | 7-2 컨텍스트 메뉴 | 고양이·강아지 사이의 부등호 이미지를 길게 누르면 크다·작다·같다 메뉴가 뜨고, 고른 부등호로 바뀌며 정답 여부가 토스트로 나옵니다. |
| `example73` | 7-3 팝업 메뉴 | 버튼을 누르면 오름차순·내림차순 팝업 메뉴가 뜨고, 고른 순서로 그림 6개가 다시 정렬됩니다. |
| `example74` | 7-4 액션바 | 화면의 `찬성`/`반대` 버튼을 누르면 액션바 아이콘 옆 숫자가 오릅니다. `⋮`의 `초기화`는 숫자를 0으로, `종료`는 앱을 닫습니다. |
| `example75` | 7-5 툴바 | 과일 수식의 답을 넣고 `결과보기`를 누르면 정답 여부 토스트와 함께 툴바의 정답/오답 수가 오릅니다. `다시 시작하기`는 새 문제를 냅니다. |

## 교수님 코드와 다른 점

- 7-1: 나머지 연산에서 `partA < partB`일 때 두 수를 맞바꾸는 코드가 `partB = partA`로 되어 있어 결과가 항상 0이었습니다. `partA = partB; partB = swap`으로 고쳤습니다.
- 7-3: `PopupMenu(applicationContext, button)`을 `PopupMenu(this, button)`으로 바꿔 팝업이 액티비티 테마를 따르게 했습니다.
- 7-4: 원본 테마가 `NoActionBar`라 액션바가 없어 `onCreateOptionsMenu`가 불리지 않고, `찬성` 버튼을 누르면 `lateinit` 변수 때문에 앱이 종료됐습니다. 7-1과 같은 `Theme.MaterialComponents.DayNight.DarkActionBar`로 바꿨습니다.
- 7-4: 강의 자료에는 찬성 레이아웃이 `yes_layout.xml`로 나오지만, 원본 코드대로 `ok_layout.xml`을 씁니다. (7-5는 `yes_layout.xml`)
- 7-5: 정답 입력칸을 `inputType="numberSigned"`로 바꾸고(답이 음수일 수 있음), `toInt()` 대신 `toIntOrNull()`로 숫자가 아닌 입력에서 앱이 종료되지 않게 했습니다.
- 공통: targetSdk 35에서는 화면이 상태바 아래까지 그려집니다(edge-to-edge). 교수님 코드의 `WindowInsets` 패딩 처리를 그대로 두었고, 액션바·상태바와 겹치지 않는지는 기기에서 확인이 필요합니다.

# 10주차 실습: 대화상자 다루기

교수님 예제 저장소 [tommyjade4ssu/mp2602](https://github.com/tommyjade4ssu/mp2602)의 `develop` 브랜치에 있는 `mp0801`~`mp0803`을 가져왔습니다. 실행 방법은 5주차와 같고, 실행 구성에서 `example81`~`example83`을 고르면 됩니다.

Kotlin 코드는 `src/main/java/com/ssu/week10/` 아래에 있습니다.

| 모듈 | 예제 | 확인할 내용 |
| --- | --- | --- |
| `example81` | 8-1 목록 대화상자 | `피자종류`를 누르면 라디오 버튼 목록에서 피자를 고르고, `예`를 누르면 피자 그림과 이름이 나옵니다. `피자토핑`은 체크박스 목록으로 토핑을 여러 개 고르면 피자 위에 토핑이 올라가고 목록이 텍스트로 나옵니다. `주문완료`에서 `예`를 누르면 `배송중....`이 나옵니다. |
| `example82` | 8-2 시간 선택 대화상자 | 시계 그림과 AM/PM 표시를 보고 `시계 불러오기`에서 시각을 고릅니다(24시간제, 주황 테마의 TimePickerDialog). 맞으면 정답 그림과 `맞았습니다`, 틀리면 `틀렸습니다` 토스트가 뜹니다. `다시 시작하기`는 새 문제를 냅니다. |
| `example83` | 8-3 사용자 정의 대화상자 | `계산기 불러오기`를 누르면 `dialog_calculate.xml`로 만든 계산기 대화상자가 뜹니다. 숫자·연산자·`=`로 계산하고, `AC`·`C`·백스페이스·소수점을 쓸 수 있습니다. `닫기`로 닫습니다. |

## 교수님 코드와 다른 점

- 8-1: 피자를 고르다 `아니오`로 취소한 뒤 다시 열어 그대로 `예`를 누르면, 체크된 피자가 아니라 취소 전에 누른 피자가 선택됐습니다. 대화상자를 열 때 선택 번호를 체크된 번호로 되돌립니다.
- 8-1: 피자를 다시 고르면 토핑 문구만 지워지고 이전 토핑 그림은 남아 있었습니다. 토핑 그림도 함께 지웁니다.
- 8-2: 문제 번호를 `(Math.random() * 3).roundToInt()`로 골라 5번 문제가 나오지 않았습니다. 5문제가 같은 확률로 나오게 고쳤습니다.
- 8-2: 고른 시각의 AM/PM으로 정답을 비교해, AM 문제에 21:15를 골라도 정답이 됐습니다. 문제에 표시된 AM/PM 기준으로 비교합니다.
- 8-3: 연산자를 이어 누를 때 중간 결과의 정수 여부를 `FirstNum`으로 판단해 `1 ÷ 2 +`가 `0 +`로 보였습니다. `ResultNum`으로 판단합니다.
- 8-3: 백스페이스로 지운 숫자가 계산 값(`SecondNum`)에 남아 있었습니다. 지운 뒤 값을 다시 읽습니다.
- 8-3: 연산자 없이 `=`를 누르면 나누기로 계산되고 식에 `null`이 찍혔습니다. 연산자를 고르기 전에는 `=`가 동작하지 않습니다.
- 8-3: 계산기를 닫았다 다시 열면 화면은 비어 있는데 이전 계산이 이어졌습니다. 열 때마다 `AC`와 같이 초기화합니다.
- 공통: 원본 테마(`Theme.Material3.DayNight.NoActionBar`)를 그대로 쓰고 이름만 `Theme.example8N`으로 바꿨습니다. 8-2의 `TimePickerStyle`(`Theme.AppCompat.Light.Dialog` 상속)도 그대로 두었습니다. 다크 모드에서 글자색이 배경과 어떻게 보이는지는 기기에서 확인이 필요합니다.

# 11주차 실습: 고급 위젯 다루기

교수님 예제 저장소 [tommyjade4ssu/mp2602](https://github.com/tommyjade4ssu/mp2602)의 `develop` 브랜치에 있는 `mp0901`~`mp0904`를 가져왔습니다. 실행 방법은 5주차와 같고, 실행 구성에서 `example91`~`example94`를 고르면 됩니다.

Kotlin 코드는 `src/main/java/com/ssu/week11/` 아래에 있습니다. 예제마다 `MainActivity.kt` 말고도 항목 클래스(`MyItem.kt`, 9-4는 `Fruit.kt`)와 어댑터(`MyAdapter.kt`, 9-4는 `OrderAdapter.kt`)가 있습니다.

| 모듈 | 예제 | 확인할 내용 |
| --- | --- | --- |
| `example91` | 9-1 리스트 뷰로 항목 추가/수정/삭제 | `추가`는 `러시안블루N`을 맨 끝에 붙입니다. 항목을 누르면 노란색으로 표시되고, `수정`은 대화상자에 넣은 몸무게로(`몸무게 10kg`), `삭제`는 `예`를 누르면 그 항목을 지웁니다. 항목을 고르지 않으면 `항목을 선택하세요`가 나옵니다. |
| `example92` | 9-2 그리드 뷰로 항목 추가/수정/삭제 | 9-1과 같은 동작을 2열 그리드로 합니다. 칸을 누르고 있는 동안은 주황색, 선택한 칸은 회색 배경(`list_selector.xml`)입니다. |
| `example93` | 9-3 스피너로 선택 항목의 이미지 출력 | 처음에는 아비시안 이미지가 나옵니다. 드롭다운에서 고양이를 고르면 아래 이미지가 바뀌고 이름이 토스트로 나옵니다. |
| `example94` | 9-4 리사이클러 뷰로 과일 개수 증감과 합계 | `+`/`-`로 과일 수량을 바꾸면 행 합계와 아래 `총 계`가 바뀝니다. 수량은 0 아래로 내려가지 않고, `×`는 그 행을 지우고 총계를 다시 계산합니다. |

## 11주차 원본에서 바꾼 부분

- 9-1, 9-2: 마지막 항목을 지운 뒤 `수정`이나 `삭제`를 누르면 지운 위치를 그대로 읽어 앱이 종료됐습니다. 삭제 후 선택 위치를 `-1`로 되돌렸습니다.
- 9-1, 9-2: 몸무게 칸을 비운 채 `수정`을 누르면 `몸무게 kg`로 덮어써졌습니다. 비어 있으면 `몸무게를 입력하세요` 토스트를 띄우고 대화상자를 닫지 않습니다.
- 9-2: `수정`을 누를 때마다 뜨던 디버그 토스트(`111 <개수> <위치>`)를 지웠습니다.
- 9-3: `onNothingSelected`의 `TODO("Not yet implemented")`는 불리면 앱이 종료되므로 아무 일도 하지 않게 바꿨습니다.
- 9-4: `×` 클릭 리스너가 bind 시점의 `position` 대신 `holder.bindingAdapterPosition`을 쓰게 했습니다. 빠르게 연속으로 지울 때 다른 행이 지워지거나 앱이 종료되는 것을 막습니다. `build.gradle.kts`에는 `androidx.recyclerview:recyclerview:1.3.2`를 직접 넣었습니다.
- 공통: 원본처럼 액션바 없는 `Theme.Material3.DayNight.NoActionBar` 테마입니다. targetSdk 35에서는 화면이 상태바 아래까지 그려지므로(edge-to-edge) 교수님 코드의 `WindowInsets` 패딩 처리를 그대로 두었습니다.

# 12주차 실습: 데이터 저장소 다루기

교수님 예제 저장소 [tommyjade4ssu/mp2602](https://github.com/tommyjade4ssu/mp2602)의 `develop` 브랜치에 있는 `mp1001`~`mp1004`를 가져왔습니다. 실행 방법은 5주차와 같고, 실행 구성에서 `example101`~`example104`를 고르면 됩니다.

Kotlin 코드는 `src/main/java/com/ssu/week12/` 아래에 있습니다. 10-4는 `MainActivity.kt` 말고도 `InsertActivity.kt`(가계부 작성), `DBHelper.kt`, `HouseKeeping.kt`, `RecyclerViewAdapter.kt`가 있습니다.

| 모듈 | 예제 | 확인할 내용 |
| --- | --- | --- |
| `example101` | 10-1 공유 환경 설정으로 구구단 점수 관리 | 곱셈 문제의 답을 넣고 `정답확인하기`를 누르면 `맞았습니다`(OK)/`틀렸습니다`(NO)가 나오고 정답률(`75.00(3/4) %`)이 바뀝니다. 앱을 껐다 켜도 정답률이 이어지고, `다시시작하기`는 `gamefile`을 지워 0%로 돌립니다. |
| `example102` | 10-2 내부 저장소로 일정 관리 | 날짜를 고르고 내용을 넣어 `저장하기`를 누르면 `/data/data/com.ssu.week12.example102/files/2025_12_25.txt`처럼 날짜별 파일이 생깁니다. 일정이 있는 날짜는 버튼이 `수정하기`, 없는 날짜는 `일정 없음` 힌트가 나옵니다. `삭제하기`는 원본처럼 모든 일정 파일을 지웁니다. 파일은 `View > Tool Windows > Device Explorer`에서 확인합니다. |
| `example103` | 10-3 외부 저장소로 이미지 뷰어 | 앱 전용 외부 저장소 `MyFileStorage` 폴더의 `.jpg`·`.png`를 파일 이름순으로 보여 주고, `이전 그림`/`다음 그림`으로 넘깁니다(`1/6`). 이미지가 없으면 `이미지가 없습니다.` 토스트와 `0/0`이 나옵니다. 이미지 넣는 방법은 아래를 보세요. |
| `example104` | 10-4 SQLite로 간단한 가계부 | `추가`로 작성 화면에 가서 날짜(`오늘`/`달력`), 수입/지출, 용도·금액·메모를 넣고 `저장`합니다. `목록`으로 돌아와 `검색`에서 기간을 고르면 그 기간의 내역이 `HKBook.db`에서 조회되어 목록으로 나옵니다. |

## 예제 10-3 이미지 넣기

이미지는 `/sdcard/Android/data/com.ssu.week12.example103/files/MyFileStorage/`에 넣습니다. 앱 전용 외부 저장소라 저장소 권한 없이 읽을 수 있습니다. 이 폴더는 앱을 한 번 실행해야 생깁니다.

1. `example103`을 한 번 실행합니다(`이미지가 없습니다.`가 나오면 정상입니다).
2. Device Explorer에서 위 폴더를 열고 오른쪽 클릭 `Upload...`로 이미지를 올리거나, 저장소 루트에서 아래 명령으로 11주차 고양이 그림 6장을 넣습니다.

```bash
D=/sdcard/Android/data/com.ssu.week12.example103/files/MyFileStorage
adb shell mkdir -p $D
i=1; for f in abyssinian angora bengal persian russianblue siamese; do adb push example91/src/main/res/drawable/$f.png $D/cat$i.png; i=$((i+1)); done
```

3. 앱을 완전히 닫았다가 다시 실행합니다. 목록은 화면을 처음 만들 때만 읽습니다.

## 12주차 원본에서 바꾼 부분

- 10-1: 정답 입력칸이 `inputType="text"`라 글자나 아주 큰 수를 넣으면 `toInt()`에서 앱이 종료됐습니다. `toIntOrNull()`로 바꿔 오답으로 처리합니다.
- 10-2: `삭제하기` 뒤에도 지운 내용과 `수정하기` 버튼이 화면에 남았습니다. 삭제 직후 현재 날짜를 다시 읽어 `일정 없음`, `저장하기`로 돌립니다. 실습 안내 문구는 "원하는 날짜의 일정 삭제"지만 실행 결과 화면(`모든 일정을 삭제했습니다`)과 교수님 코드는 전체 삭제라 전체 삭제를 유지했습니다.
- 10-3: `listFiles()`는 순서를 보장하지 않아 이미지 순서가 기기마다 달랐습니다. 파일 이름순으로 정렬합니다.
- 10-4: 저장 토스트에 `show()`가 빠져 `저장되었습니다`가 보이지 않았습니다.
- 10-4: 금액을 비운 채 `저장`하면 앱이 종료됐습니다. `금액을 입력하세요` 토스트를 띄우고 저장하지 않습니다.
- 10-4: 값을 SQL 문자열에 직접 붙여 용도·메모에 작은따옴표(`'`)가 있으면 앱이 종료됐습니다. `?` 바인딩으로 바꿨습니다. `build.gradle.kts`에는 `androidx.recyclerview:recyclerview:1.3.2`를 직접 넣었습니다.
- 공통: 원본처럼 액션바 없는 `Theme.Material3.DayNight.NoActionBar` 테마이고 이름만 `Theme.example10N`으로 바꿨습니다.

# 14주차 실습: 웹 서버 연동 다루기

교수님 예제 저장소 [tommyjade4ssu/mp2602](https://github.com/tommyjade4ssu/mp2602)의 `develop` 브랜치에 있는 `mp1401`~`mp1404`와 서버 코드(`mp1403/php`, `mp1404/game`)를 가져왔습니다. 앱 실행 방법은 5주차와 같고, 실행 구성에서 `example141`~`example144`를 고르면 됩니다. 14-3, 14-4는 앱보다 서버를 먼저 띄워야 합니다.

Kotlin 코드는 `src/main/java/com/ssu/week14/` 아래에 있고, 서버 코드는 `server/` 아래에 있습니다.

| 모듈 | 예제 | 확인할 내용 |
| --- | --- | --- |
| `example141` | 14-1 웹 뷰 | 주소창에 `www.naver.com`을 넣고 이동(▶) 버튼을 누르면 앱 안 웹 뷰에 페이지가 열립니다. 링크를 몇 번 누른 뒤 ◀/▶ 버튼이나 기기 뒤로 가기로 방문 기록을 오갑니다. |
| `example142` | 14-2 OkHttp + OpenWeatherMap | `Seoul`을 넣고 `날씨 조회하기`를 누르면 현재 온도·날씨 설명·조회 시각과 날씨 아이콘이 나옵니다. 없는 도시(`abcxyz`)는 `도시 정보를 찾을 수 없습니다.`가 나옵니다. API 키가 필요합니다. |
| `example143` | 14-3 PHP 서버와 숫자 야구 | 이름을 넣고 3자리 숫자를 맞힙니다(`1 스트라이크, 1 볼`, `아웃!`). `3 스트라이크!`면 이름과 시도 횟수가 `save_score.php`로 저장되고 `점수 전송 완료!` 토스트가 뜹니다. `최고 점수 확인`은 `최고 점수: 이름 - N회`를 보여 줍니다. |
| `example144` | 14-4 Spring Boot 서버와 숫자 맞히기 | `게임 시작`을 누르면 서버 안내 문구가 나오고, 1~100 숫자를 넣고 `확인`을 누르면 `결과: Up! (1회 시도)`처럼 나옵니다. 정답이면 `정답입니다!` 토스트가 뜹니다. |

## 키와 서버 주소 설정

API 키와 서버 주소는 커밋하지 않도록 `local.properties`(gitignore 대상)에서 읽어 `BuildConfig`에 넣습니다. 값을 바꾼 뒤에는 Gradle Sync 후 다시 실행합니다.

```properties
# 14-2: https://openweathermap.org 에서 발급한 키. 비어 있으면 조회 시 키를 넣으라는 토스트가 뜹니다.
OPENWEATHER_API_KEY=<발급받은 키>
# 14-3, 14-4: 생략하면 에뮬레이터에서 PC를 가리키는 10.0.2.2를 씁니다.
# 실제 폰은 PC와 같은 Wi-Fi에서 PC의 IP를 적습니다(예: http://192.168.0.2:8000/number_baseball/).
BASEBALL_SERVER_URL=http://10.0.2.2:8000/number_baseball/
GAME_SERVER_URL=http://10.0.2.2:8080/game/
```

새로 발급한 OpenWeatherMap 키는 활성화까지 시간이 걸려, 그동안은 `API 키가 유효하지 않습니다.`가 나올 수 있습니다.

## 14-3 PHP 서버 실행

교수님 실습은 WSL의 Apache+PHP+MariaDB를 썼지만, PHP 내장 서버로도 같은 주소로 띄울 수 있습니다. PHP에는 `mysqli` 확장이 있어야 합니다(Homebrew `php`에 포함).

```bash
brew install php                                               # PHP가 없을 때만
mysql -u root -p < server/php/number_baseball/create_table.sql # DB와 scores 테이블 생성(처음 한 번)
DB_PASS='<MySQL root 비밀번호>' php -S 0.0.0.0:8000 -t server/php
```

DB 접속 정보는 환경 변수 `DB_HOST`·`DB_USER`·`DB_PASS`·`DB_NAME`으로 바꿀 수 있고, 없으면 교수님 값(`localhost`, `root`, `12345`, `number_baseball`)을 씁니다. 브라우저에서 `http://localhost:8000/number_baseball/phpinfo.php`로 PHP와 mysqli를, `http://localhost:8000/number_baseball/get_high_score.php`로 응답 JSON을 확인할 수 있습니다.

## 14-4 Spring Boot 서버 실행

JDK 17 이상이 필요하고, Gradle은 wrapper가 내려받습니다.

```bash
cd server/springboot-game
./gradlew bootRun        # 8080 포트, 종료는 Ctrl+C
```

브라우저에서 `http://localhost:8080/`을 열면 같은 API를 쓰는 웹 게임 화면이 나옵니다. `curl http://localhost:8080/game/start`, `curl "http://localhost:8080/game/guess?number=50"`으로 응답을 확인할 수 있습니다.

## 교수님 코드와 다른 점

- 공통: 서버 주소를 소스에 적는 대신 `local.properties`의 `BASEBALL_SERVER_URL`·`GAME_SERVER_URL`을 쓰고, 기본값은 에뮬레이터용 `10.0.2.2`입니다. 14-2의 `apiKey`도 `OPENWEATHER_API_KEY`에서 읽습니다. OkHttp(4.12.0)와 Glide(4.16.0)는 버전 카탈로그 없이 좌표로 넣었습니다.
- 14-1: 스킴 없이 입력한 주소에 `http://`를 붙여 HTTP 차단 오류 페이지(`ERR_CLEARTEXT_NOT_PERMITTED`)가 떴습니다. `https://`를 붙입니다.
- 14-2: 응답 JSON 파싱 실패, 응답 전에 화면을 닫은 뒤의 Glide 로드에서 앱이 종료되던 것을 막았습니다. 401(키 오류)은 따로 안내하고, 도시 이름은 쿼리 파라미터로 인코딩하며, `조회 시각` 줄이 밀려 보이던 들여쓰기를 맞췄습니다.
- 14-3: 점수가 하나도 없을 때(`null`)나 서버 오류 문구가 올 때 `최고 점수 확인`에서 앱이 종료됐습니다. 이제 `저장된 점수가 없습니다.` 또는 받은 문구를 보여 줍니다. 서버가 저장에 실패해도 `점수 전송 완료!`가 뜨던 것은 `점수 저장 성공!` 응답일 때만 뜨게 했습니다.
- 14-4: 큰 숫자(예: `99999999999`)를 보내면 서버의 400 오류 JSON에 `message`가 없어 앱이 종료됐습니다. 오류 상태를 화면에 보여 줍니다.
- 서버: `save_score.php`는 작은따옴표가 든 이름에서 SQL이 깨지던 것을 prepared statement로 고쳤고, 두 PHP 파일의 DB 접속 정보를 환경 변수로 덮어쓸 수 있게 했습니다. Spring Boot 서버는 그대로이고, `gradlew`에 실행 권한만 붙였습니다.
