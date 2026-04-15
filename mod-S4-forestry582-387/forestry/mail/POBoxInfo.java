// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail;

public class POBoxInfo
{
    public final int playerLetters;
    public final int tradeLetters;
    
    public POBoxInfo(final int playerLetters, final int tradeLetters) {
        this.playerLetters = playerLetters;
        this.tradeLetters = tradeLetters;
    }
    
    public boolean hasMail() {
        return this.playerLetters > 0 || this.tradeLetters > 0;
    }
}
