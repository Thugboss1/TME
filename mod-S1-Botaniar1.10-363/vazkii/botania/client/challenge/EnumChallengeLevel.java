// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.challenge;

public enum EnumChallengeLevel
{
    EASY("botania.challengelevel.easy"), 
    NORMAL("botania.challengelevel.normal"), 
    HARD("botania.challengelevel.hard"), 
    LUNATIC("botania.challengelevel.lunatic");
    
    final String name;
    
    private EnumChallengeLevel(final String name) {
        this.name = name;
    }
    
    public String getName() {
        return this.name;
    }
}
