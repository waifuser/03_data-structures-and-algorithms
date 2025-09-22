package com.ohgiraffers.section05.deque;

import java.util.ArrayDeque;
import java.util.Deque;

public class Practice1 {

    static class Ballon {
        int order;
        int noteValue;

        Ballon(int order, int noteValue) {
            this.order = order;
            this.noteValue = noteValue;
        }
    }

    public String solution(Integer[] notes) {
        StringBuilder sb = new StringBuilder();

        /* 풍선을 Deque에 삽입 */
        Deque<Ballon> ballons = new ArrayDeque<>();
        for(int i = 0; i < notes.length; i++) {
            ballons.addLast(new Ballon(i + 1, notes[i]));
        }




        return sb.toString();
    }
}
