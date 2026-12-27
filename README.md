<picture>
  <source media="(prefers-color-scheme: dark)" srcset="docs/images/banner-dark.svg">
  <img src="docs/images/banner-light.svg" alt="바둑알 나눠 갖기. 두 스레드가 한 스택에서 하나씩 꺼내기. Java · Thread · synchronized" width="100%">
</picture>

# 바둑알 나눠 갖기

두 스레드가 스택 하나에 쌓인 바둑알을 하나씩 꺼내 가는 연습입니다. 여러 스레드가 같은 자료를 함께 쓸 때 무엇을 지켜야 하는지 익히려고 만들었습니다.

- **누가:** 개인
- **쓴 것:** Java, `Thread`, `synchronized`

## 실행

JDK 8 이상이 필요합니다.

```
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

바둑알 수를 넣으면 이렇게 나옵니다. 누가 몇 개를 가져가는지는 실행할 때마다 다릅니다.

```
바둑알 갯수를 정해주세요.
6
1라운드 가져간 사람 : User1
2라운드 가져간 사람 : User2
3라운드 가져간 사람 : User1
4라운드 가져간 사람 : User2
5라운드 가져간 사람 : User1
6라운드 가져간 사람 : User1
User2 가진 바둑알 갯수 : 2
User1 가진 바둑알 갯수 : 4
```

## 구조

| 파일 | 하는 일 |
|---|---|
| [Stack.java](src/Stack.java) | 바둑알을 담는 스택. 꺼내는 `pop`은 한 번에 한 스레드만 들어옴 |
| [User1.java](src/User1.java), [User2.java](src/User2.java) | 바둑알을 꺼내고 자기 개수를 세는 스레드 |
| [Main.java](src/Main.java) | 바둑알을 쌓고 두 스레드를 시작한 뒤 끝날 때까지 기다림 |

`pop`에 `synchronized`가 없으면 두 스레드가 같은 바둑알을 함께 가져가거나, 비어 있는 스택에서 꺼내려 할 수 있습니다.

## 지금 다시 한다면

- `pop` 안에서 0.5~3초를 쉽니다. 쉬는 동안 다른 스레드도 기다리게 되므로, 쉬는 코드를 `pop` 밖으로 빼겠습니다.
- `notify`는 있지만 `wait`가 없어 하는 일이 없습니다. 지우거나, 번갈아 꺼내도록 `wait`와 짝을 맞추겠습니다.
- `User1`과 `User2`는 이름만 다릅니다. 이름을 받는 클래스 하나로 합치겠습니다.
