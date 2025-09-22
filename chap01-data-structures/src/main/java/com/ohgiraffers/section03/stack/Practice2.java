package com.ohgiraffers.section03.stack;

import java.util.Stack;

public class Practice2 {
    public int solution(String input) {
        // 토막 갯수 누적
        int sum = 0;
        // 레이저 판별용 직전 문자 대입, 초기값 없는것과 같은 ')' 삽입
        char temp = ')';
        // 레이저에 의해 짤릴때 추가할 쇠짝대기는 스택 수에 비례
        Stack<Character> ironBar = new Stack<>();

        // 입력 문자 만큼 순회 실시
        for(char c : input.toCharArray()) {
            if (c == '(') {
                ironBar.push(c);
                sum += 1;
                temp = c;
            } else {
                // 레이저로 판별시 특수 인터렉션
                if (temp == '(') {
                    sum -= 1;
                    // 레이저 문자 제외 스택 사이즈만큼 쇠짝대기 새로 추가
                    sum += ironBar.size() - 1;
                }
                // 기본 인터렉션
                temp = c;
                ironBar.pop();
            }
        }
        return sum;
    }
}
