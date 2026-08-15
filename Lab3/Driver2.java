public class Driver2
{
    public static void main(String[]args)
    {
        Card[] cards = new Card[3];
        Card[] cardsToAdd ={
            new Card("Ace", "Spades"),
            new Card("King", "Hearts"),
            new Card("Ace", "Spades")
        };

        int cardCount = 0;
        boolean duplicateReported = false;
        for(Card card : cardsToAdd)
        {
            for(int i=0;i<cardCount;i++)
            {
                if(card.equals(cards[i]))
                {
                    if(!duplicateReported)
                    {
                        System.out.println("Duplicate found: " + card);
                        duplicateReported = true;
                    }
                    break;
                }
            }
            cards[cardCount] = card;
            cardCount++;
        }
    }
}