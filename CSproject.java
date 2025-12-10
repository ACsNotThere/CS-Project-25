package education;
import java.io.*;
import java.lang.Math;

public class CSproject {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		// AC, 2025/04/04, Project (Adventure game)
		BufferedReader options = new BufferedReader(new InputStreamReader(System.in));
		System.out.println("Welcome to the super duper simple game! Press 1-3 for dialogue");
		int option = Integer.parseInt(options.readLine());
		int D20 = (int)(Math.random() * 20);
		double totalEXP = 0; //EXP
		double totalHP = 100; //HP out of Max HP
		double maxTotalHP = 100; //Max HP
		double totalMoney = 0; //Money
		switch(option) {
		case 1:
			System.out.println("Ok sigma skibidi lets do this");
			break;
		case 2:
			System.out.println("Ok vro");
			break;
		case 3:
			System.out.println("...");
			break;
		}
		System.out.println("You have just turned the golden age where you can finally go on your own adventures!\nPlease press 1-3 on what you would like to do:");
		System.out.println("1: Go\n2: Stay in town (for a bit)\n3: Feel chickened out that you don't go");
		option = Integer.parseInt(options.readLine());
		switch(option) {
		case 1:
			System.out.println("You go.");
			break;
		case 2:
			System.out.println("Staying in town? Ok, but you're still going. I will say that you have gained $50 from looting and parent allowance.");
			totalMoney += 50;
			break;
		case 3:
			System.out.println("Lazy bum you're going anyways");
			break;
		}
		System.out.println("In the bushes, you see a toddler. He is also accompanied by a pet that doesn't seem very friendly though. What do you do?");
		System.out.println("1: Challenge him\n2: Challenge his pet\n3: Challenge them both");
		option = Integer.parseInt(options.readLine());
		switch(option) {
		case 1:
			System.out.println("You won against the toddler!\nGained 1 EXP.");
			totalEXP += 1;
			break;
		case 2:
			System.out.println("You won against the pet!\nLost 15 HP.\nGained 1.69420 EXP.");
			totalEXP += 1.69420;
			totalHP -= 15;
			break;
		case 3:
			System.out.println("You won against both of them!\nLost 30 HP.\nGained 2.69420 EXP.");
			totalEXP += 2.69420;
			totalHP -= 30;
			break;
		}
		System.out.println("Congratulations on your first battle! It's also worth noting that you fisted them to near death.");
		System.out.println("There is a resting place up ahead. Would you like to consult your statistics before you enter? (1-2)");
		System.out.println("1: Yay\n2: Nay");
		option = Integer.parseInt(options.readLine());
		switch(option) {
		case 1:
			System.out.println("You are a brokie with $" + totalMoney + ".");
			System.out.println("You also happen to have " + totalHP + "/" + maxTotalHP + " HP.");
			System.out.println("You have a total experience of " + totalEXP + " EXP.");
			break;
			
		case 2:
			System.out.println("Ok. I suppose we move on then.");
			break;
		}
		System.out.println("You spend some time at your resting place. It fully restores your HP!");
		totalHP += maxTotalHP - totalHP;
		System.out.println("\nA hazy forest envelops your vision. You decide to enter.\nIn the forest, you see a short goblin named Harold. Harold draws his sword and readies into his fighting stance. What will you do?");
		System.out.println("1: Fight the goblin\n2: Run away");
		option = Integer.parseInt(options.readLine());
		System.out.println();
		switch(option) {
		case 1:
			System.out.println("You were successful in beating the goblin!\nLost 35 HP.\nGained 25 EXP.\nEarned $20.");
			totalHP -= 30;
			totalEXP += 25;
			totalMoney += 20;
			break;
		case 2:
			System.out.println("Watthesigma");
			break;
		}
		System.out.println("Ok, but that was just one goblin out of 9,223,372,036,854,775,807 goblins in that forest.\nWould you like to evade the goblins or fight the goblins (only a few)?");
		System.out.println("1: Fight\n2: Evade\n3: die");
		option = Integer.parseInt(options.readLine());
		switch(option) {
		case 1:
			System.out.println("go my D20 dice (20 is untouched, 15-19 is minimal damage, 5-14 is moderate damage, 2-4 is severe damage and 1 is cooked)");
			System.out.println("You rolled a(n) " + (D20 + 1) + ".");
			if (D20 == 19) {
				System.out.println("HOWWWW\nGained 100 EXP.\nEarned $10,000");
				totalEXP += 100;
				totalMoney += 10000;
			}
			else if (D20 >= 14 && D20 <= 18 ) {
				System.out.println("Minor damage lowkey, you got this\nLost 1 HP.\nGained 75 EXP.\nEarned $6,942.");
				totalHP -= 1;
				totalEXP += 75;
				totalMoney += 6942;
			}
			else if (D20 >= 4 && D20 <= 13) {
				System.out.println("Oh dang you kinda got cooked ngl\nLost 40 HP.\nGained 50 EXP.\nEarned $3,000");
				totalHP -= 40;
				totalEXP += 50;
				totalMoney += 3000;
			}
			else if(D20 >= 1 && D20 <= 3) {
				System.out.println("Sheesh bro you lookin real hurt now\nLost 64 HP.\nGained 65 EXP.\nEarned $1,500.");
				totalHP -= 64;
				totalEXP += 65;
				totalMoney += 1500;			
			}
			else if(D20 == 0) {
				System.out.println("ggez you're not him buddy");
				System.exit(0);
			}
			break;
		case 2:
			System.out.println("you a bum vro, but i'm rolling a D20 (16-20 is successful evasion, 5-15 is slightly successful and 1-4 is unsuccessful evasion)");
			System.out.println("You rolled a(n) " + (D20 + 1) + ".");
			if (D20 >= 15) {
				System.out.println("lucky bum u made it out of the forest from the 9,223,372,036,854,775,807 goblins.\nDid I forget to tell you that they are all shortsighted?");
			}
			else if (D20 <= 14 && D20 >= 4) {
				System.out.println("you get jumped by a few, but you manage to shrug them off.\nLost 50 HP.");
				totalHP -= 50;
			}
			else if (D20 <= 3) {
				System.out.println("cooked ggez");
				System.exit(0);
			}
			break;
		case 3:
			System.out.println("bum boy loool ggez");
			System.exit(0);
		}
		int classesCheck = classes(totalEXP);
		if (totalHP >= 50) {
			System.out.println("Somehow unscathed, you walk out of the forest with mere bruises and cuts.\nAhead of you, however, is a small park of people, notably with toddlers and pets. What would you like to do?");
		}
		else if (totalHP <= 49) {
			System.out.println("Brutally wounded with gashes, you walk out of the forest with your life still at threat.\nAhead of you, however, is a small park of people, notably with toddlers and pets. What would you like to do?");
		}
		if (classesCheck == 1) {
			System.out.println("1: Give them 'Free Candy'\n2: Just leave\n3: Feint (you'll see what happens)");
			option = Integer.parseInt(options.readLine());
			switch(option) {
			case 1:
				System.out.println("With your charisma (aka rizz), you were able to deceive a handful of toddlers into a FREE ROBUX trap where they get brutally mauled and fisted by V1 from Ultrakill!");
				break;
			case 2:
				System.out.println("Typical bum boy behaviour smh");
				break;
			case 3:
				if (totalHP == 1) {
					System.out.println("You attempt a feint by dropping dead on the ground. With your wounds however, you actually succumb to death right after dropping dead.");
					System.exit(0);
				}
				else {
					System.out.println("You feint and manage to garner attention. In reality, you were able to distract the adults with 'magic' and send the toddlers to the FREE ROBUX obby.");
				}
				break;
			}
		}
		else {
			System.out.println("1: Attempt to beat them\n2: Just leave");
			option = Integer.parseInt(options.readLine());
			switch(option) {
			case 1:
				System.out.println("You attempt to beat them.");
				totalHP -= 30;
				HPChecker(totalHP);
				System.out.println("You lost 30 HP in the process (gee those adults were strong).\nMugged $1,000.\nGained 0.69 EXP.");
				totalMoney += 1000;
				totalEXP += 0.69;
				break;
			case 2:
				System.out.println("Typical bum boy behaviour smh");
				break;
			}
		}
		System.out.println("As you leave, you are approached by a rather hairy man with raisin-colored robes. He doesn't seem to come with inherently evil intentions, though your assumptions fade when he asks:");
		System.out.println("'Hey kid, I heard you like adventure and problem solving. Want to solve my not-so-hard problem for a buddy?'");
		System.out.println("1: yes\n2: yes\n3: yes");
		option = Integer.parseInt(options.readLine());
		System.out.println("Ok then, read this question carefully.\nLet A be an integer from 0-9 such that 112A + 79A0 + A542 = 15A28.\nNow, let B and C be ordered pair integers from 0-9 such that the sums of 7BBC + B85C = 15A28.\nDetermine the values of A, B and C.\nI will ask for answer A, then B then C. If you get one value incorrect, you lose.\n(TIP: The value of A can be brute-forced, but the values of B and C require basic algebra at the very minimum.)");
		System.out.println("Value of A:");
		int answer = Integer.parseInt(options.readLine());
		if (answer == 6) {
			System.out.println("Value of B:");
			answer = Integer.parseInt(options.readLine());
			}
		else {
				System.out.println("u better be cooking in math still");
				System.exit(0);
			}
			if (answer == 7) {
				System.out.println("Value of C:");
				answer = Integer.parseInt(options.readLine());
			}
			else {
					System.out.println("u better be cooking in math still");
					System.exit(0);
				}
				if (answer == 4) {
					System.out.println("You win!");
					System.out.println("Total money: " + "$" + totalMoney);
					System.out.println("Total EXP: " + totalEXP + " EXP");
					System.out.println("HP left: " + totalHP + "/" + maxTotalHP);
				}
				else {
					System.out.println("u better be cooking in math still");
					System.exit(0);
				}
			}
	// Unfinished methods
	public static void HPChecker(double GameOver) {
		if(GameOver <= 0) {
			System.out.println("Ggez game over");
			System.exit(0);
		}
	}
	public static int classes(double EXPcheck) throws NumberFormatException, IOException {
		if (EXPcheck >= 100) {
			System.out.println("As you consolidate your adventure, you brainstormed a few ways in order to effectively beat your opponents.\nWhich general way would you like to learn?");
			System.out.println("1: Through power\n2: Through ACTing\n3: Through deceit");
			BufferedReader options = new BufferedReader(new InputStreamReader(System.in));
			int option = Integer.parseInt(options.readLine());
			switch(option) {
			case 1:
				System.out.println("You will now learn to be able to beat your enemies to death more effectively!");
				break;
			case 2:
				System.out.println("You will now learn to be able to win your battles through the power of kindness and friendship!");
				break;
			case 3:
				System.out.println("You will now learn to be able to deceive your enemies!");
				return 1;
			}
			return 0;
		}
		else {
			return 0;
		}
	}
}