package com.codegym;

public class TennisGame {

	private static final String SUBTRACTION = "-";
	private static final String WIN_FOR_PLAYER2 = "Win for player2";
	private static final String WIN_FOR_PLAYER1 = "Win for player1";
	private static final String ADVANTAGE_PLAYER2 = "Advantage player2";
	private static final String ADVANTAGE_PLAYER1 = "Advantage player1";
	private static final String FORTY = "Forty";
	private static final String THIRTY = "Thirty";
	private static final String FIFTEEN = "Fifteen";
	private static final String LOVE = "Love";
	private static final String DEUCE = "Deuce";
	private static final String FORTY_ALL = "Forty-All";
	private static final String THIRTY_ALL = "Thirty-All";
	private static final String FIFTEEN_ALL = "Fifteen-All";
	private static final String LOVE_ALL = "Love-All";

	public static String getScore(String player1Name, String player2Name, int player1Score, int player2Score) {
		String score = "";
		if (player1Score == player2Score) {
			score = getEqualScore(player1Score);
		} else if (player1Score >= 4 || player2Score >= 4) {
			score = getAdvantageOrWinScore(player1Score, player2Score);
		} else {
			score = getNormalScore(player1Score, player2Score, score);
		}
		return score;
	}

	private static String getNormalScore(int player1Score, int player2Score, String score) {
		int currentScore = 0;
		for (int i = 1; i < 3; i++) {
			if (i == 1)
				currentScore = player1Score;
			else {
				score += SUBTRACTION;
				currentScore = player2Score;
			}
			switch (currentScore) {
			case 0:
				score += LOVE;
				break;
			case 1:
				score += FIFTEEN;
				break;
			case 2:
				score += THIRTY;
				break;
			case 3:
				score += FORTY;
				break;
			}
		}
		return score;
	}

	private static String getAdvantageOrWinScore(int player1Score, int player2Score) {
		String score;
		int scoreDifference = player1Score - player2Score;
		if (scoreDifference == 1)
			score = ADVANTAGE_PLAYER1;
		else if (scoreDifference == -1)
			score = ADVANTAGE_PLAYER2;
		else if (scoreDifference >= 2)
			score = WIN_FOR_PLAYER1;
		else
			score = WIN_FOR_PLAYER2;
		return score;
	}

	private static String getEqualScore(int player1Score) {
		String score;
		switch (player1Score) {
		case 0:
			score = LOVE_ALL;
			break;
		case 1:
			score = FIFTEEN_ALL;
			break;
		case 2:
			score = THIRTY_ALL;
			break;
		case 3:
			score = FORTY_ALL;
			break;
		default:
			score = DEUCE;
			break;

		}
		return score;
	}
}