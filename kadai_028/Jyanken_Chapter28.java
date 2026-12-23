package kadai_028;

import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Jyanken_Chapter28 {
	public String getMyChoice() {
		System.out.println("自分のじゃんけんの手を入力しましょう");
		System.out.println("グーはrockのrを入力しましょう");
		System.out.println("チョキはscissorsのsを入力しましょう");
		System.out.println("パーはpaperのpを入力しましょう");
		
		
		Scanner scanner = new Scanner(System.in);
		
		String input = scanner.nextLine();
		
		scanner.close();
		
		while( (!input.equals("r")) && (!input.equals("s")) && (!input.equals("p"))) {
			throw new InputMismatchException();
		}
		
		return input;
	}
	
	public String getRandom() {
		String[] hands = {"r" ,"s" ,"p"};
		
		int random = (int) Math.floor(Math.random() * 3);
		
		String hand = hands[random];
		
		return hand;
	}
	
	public void playGame(String myHand, String yourHand) {
		HashMap<String, String> rsp = new HashMap<>();
		
		rsp.put("r", "グー");
		rsp.put("s", "チョキ");
		rsp.put("p", "パー");
		
		System.out.println("自分の手は" + rsp.get(myHand) + ",対戦相手の手は" + rsp.get(yourHand));
		
		
		if(myHand.equals(yourHand)) {
			
			System.out.println("あいこです");
			
		} else if(myHand.equals("r")) {
			
			switch(yourHand) {
				case "p" -> System.out.println("自分の負けです");
				case "s" -> System.out.println("自分の勝ちです");	
			} 
		} else if(myHand.equals("s")) {
			
			switch(yourHand) {
				case "r" -> System.out.println("自分の負けです");
				case "p" -> System.out.println("自分の勝ちです");	
			} 
			
		} else if(myHand.equals("p")) {
			
			switch(yourHand) {
				case "s" -> System.out.println("自分の負けです");
				case "r" -> System.out.println("自分の勝ちです");	
			} 
			
		}
		
	}
	
	
}
