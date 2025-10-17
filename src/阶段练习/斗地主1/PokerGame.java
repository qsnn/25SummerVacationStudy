package 阶段练习.斗地主1;

import java.util.ArrayList;
import java.util.Collections;

public class PokerGame {
    static ArrayList<String> list = new ArrayList<>();
    static{
        String[] color = {"♠","♥","♣","♦"};
        String[] number = {"3","4","5","6","7","8","9","10","J","Q","K","A","2"};

        for (String c : color) {
            for (String n : number) {
                list.add(c + n);
            }
        }
        list.add("小王");
        list.add("大王");
    }

    public PokerGame(){
        //洗牌
        Collections.shuffle(list);

        //发牌
        ArrayList player1 = new ArrayList();
        ArrayList player2 = new ArrayList();
        ArrayList player3 = new ArrayList();
        ArrayList lord = new ArrayList();

        for (int i = 0; i < list.size(); i++) {
            String poker = list.get(i);
            if(i <= 2){
                lord.add(poker);
                continue;
            } else if (i % 3 == 0) {
                player1.add(poker);
            } else if(i % 3 == 1) {
                player2.add(poker);
            } else {
                player3.add(poker);
            }
        }

        //看牌
        lookPoker("底牌",lord);
        lookPoker("张老头", player1);
        lookPoker("锅盖", player2);
        lookPoker("茅台", player3);
    }

    public void lookPoker(String name, ArrayList<String> list){
        System.out.print(name + ":");
        System.out.println(list);
    }

    public void sortPoker(){

    }
}
