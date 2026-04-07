package com.spacesurvival.card;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 卡牌堆
 */
public class Deck {
    private List<Card> cards;
    private List<Card> discardPile;
    
    public Deck() {
        this.cards = new ArrayList<>();
        this.discardPile = new ArrayList<>();
    }
    
    /**
     * 添加卡牌到牌堆
     */
    public void addCard(Card card) {
        cards.add(card);
    }
    
    /**
     * 添加多张卡牌
     */
    public void addCards(List<Card> cardList) {
        cards.addAll(cardList);
    }
    
    /**
     * 洗牌
     */
    public void shuffle() {
        Collections.shuffle(cards);
    }
    
    /**
     * 抽一张卡
     */
    public Card draw() {
        if (cards.isEmpty()) {
            if (discardPile.isEmpty()) {
                return null;  // 没有卡了
            }
            // 重洗弃牌堆
            cards.addAll(discardPile);
            discardPile.clear();
            shuffle();
        }
        return cards.remove(cards.size() - 1);
    }
    
    /**
     * 抽多张卡
     */
    public List<Card> draw(int count) {
        List<Card> drawn = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            Card card = draw();
            if (card != null) {
                drawn.add(card);
            } else {
                break;
            }
        }
        return drawn;
    }
    
    /**
     * 弃牌
     */
    public void discard(Card card) {
        discardPile.add(card);
    }
    
    /**
     * 剩余卡牌数量
     */
    public int remainingCards() {
        return cards.size();
    }
    
    /**
     * 清空牌堆
     */
    public void clear() {
        cards.clear();
        discardPile.clear();
    }
    
    public int size() {
        return cards.size();
    }
}
