// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.api;

public enum CardState
{
    OK(1), 
    NO_TARGET(2), 
    OUT_OF_RANGE(3), 
    INVALID_CARD(4), 
    CUSTOM_ERROR(5);
    
    private final int index;
    
    private CardState(final int index) {
        this.index = index;
    }
    
    public int getIndex() {
        return this.index;
    }
    
    public static CardState fromInteger(final int value) {
        switch (value) {
            case 1: {
                return CardState.OK;
            }
            case 2: {
                return CardState.NO_TARGET;
            }
            case 3: {
                return CardState.OUT_OF_RANGE;
            }
            case 4: {
                return CardState.INVALID_CARD;
            }
            case 5: {
                return CardState.CUSTOM_ERROR;
            }
            default: {
                return CardState.CUSTOM_ERROR;
            }
        }
    }
}
