// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.api.conditionals;

import java.util.LinkedHashMap;
import net.minecraft.util.text.translation.I18n;
import jeresources.api.render.TextModifier;
import java.util.Map;

public class Conditional
{
    public static final Map<Conditional, Conditional> reverse;
    public static final Conditional magmaCream;
    public static final Conditional slimeBall;
    public static final Conditional rareDrop;
    public static final Conditional silkTouch;
    public static final Conditional equipmentDrop;
    public static final Conditional affectedByLooting;
    public static final Conditional powered;
    public static final Conditional burning;
    public static final Conditional notBurning;
    public static final Conditional wet;
    public static final Conditional notWet;
    public static final Conditional hasPotion;
    public static final Conditional hasNoPotion;
    public static final Conditional beyond;
    public static final Conditional nearer;
    public static final Conditional raining;
    public static final Conditional dry;
    public static final Conditional thundering;
    public static final Conditional notThundering;
    public static final Conditional moonPhase;
    public static final Conditional notMoonPhase;
    public static final Conditional pastTime;
    public static final Conditional beforeTime;
    public static final Conditional pastWorldTime;
    public static final Conditional beforeWorldTime;
    public static final Conditional pastWorldDifficulty;
    public static final Conditional beforeWorldDifficulty;
    public static final Conditional gameDifficulty;
    public static final Conditional notGameDifficulty;
    public static final Conditional inDimension;
    public static final Conditional notInDimension;
    public static final Conditional inBiome;
    public static final Conditional notInBiome;
    public static final Conditional onBlock;
    public static final Conditional notOnBlock;
    public static final Conditional below;
    public static final Conditional above;
    public static final Conditional playerOnline;
    public static final Conditional playerOffline;
    public static final Conditional playerKill;
    public static final Conditional notPlayerKill;
    public static final Conditional aboveLooting;
    public static final Conditional belowLooting;
    public static final Conditional killedBy;
    public static final Conditional notKilledBy;
    protected String text;
    protected String colour;
    
    public Conditional() {
        this.colour = "";
    }
    
    public Conditional(final String text, final TextModifier... textModifiers) {
        this.colour = "";
        this.text = text;
        for (final TextModifier textModifier : textModifiers) {
            this.colour += textModifier.toString();
        }
    }
    
    public Conditional(final String text, final Conditional opposite) {
        this(text, new TextModifier[0]);
        this.colour = opposite.colour;
        Conditional.reverse.put(opposite, this);
        Conditional.reverse.put(this, opposite);
    }
    
    @Override
    public String toString() {
        return this.colour + I18n.func_74838_a(this.text);
    }
    
    static {
        reverse = new LinkedHashMap<Conditional, Conditional>();
        magmaCream = new Conditional("jer.magmaCream.text", new TextModifier[] { TextModifier.darkRed });
        slimeBall = new Conditional("jer.slimeBall.text", new TextModifier[] { TextModifier.lightGreen });
        rareDrop = new Conditional("jer.rareDrop.text", new TextModifier[] { TextModifier.purple });
        silkTouch = new Conditional("jer.worldgen.silkTouch", new TextModifier[] { TextModifier.darkCyan });
        equipmentDrop = new Conditional("jer.equipmentDrop.text", new TextModifier[] { TextModifier.lightCyan });
        affectedByLooting = new Conditional("jer.affectedByLooting.text", new TextModifier[] { TextModifier.lightCyan });
        powered = new Conditional("jer.powered.text", new TextModifier[] { TextModifier.lightCyan });
        burning = new Conditional("jer.burning.text", new TextModifier[] { TextModifier.lightRed });
        notBurning = new Conditional("jer.notBurning.text", Conditional.burning);
        wet = new Conditional("jer.wet.text", new TextModifier[] { TextModifier.lightCyan });
        notWet = new Conditional("jer.notWet.text", Conditional.wet);
        hasPotion = new Conditional("jer.hasPotion.text", new TextModifier[] { TextModifier.pink });
        hasNoPotion = new Conditional("jer.hasNoPotion.text", Conditional.hasPotion);
        beyond = new Conditional("jer.beyond.text", new TextModifier[] { TextModifier.darkGreen });
        nearer = new Conditional("jer.nearer.text", Conditional.beyond);
        raining = new Conditional("jer.raining.text", new TextModifier[] { TextModifier.lightGrey });
        dry = new Conditional("jer.dry.text", Conditional.raining);
        thundering = new Conditional("jer.thundering.text", new TextModifier[] { TextModifier.darkGrey });
        notThundering = new Conditional("jer.notThundering.text", Conditional.thundering);
        moonPhase = new Conditional("jer.moonPhase.text", new TextModifier[0]);
        notMoonPhase = new Conditional("jer.notMoonPhase.text", Conditional.moonPhase);
        pastTime = new Conditional("jer.pastTime.text", new TextModifier[] { TextModifier.lilac });
        beforeTime = new Conditional("jer.beforeTime.text", Conditional.pastTime);
        pastWorldTime = new Conditional("jer.pastWorldTime.text", new TextModifier[] { TextModifier.purple });
        beforeWorldTime = new Conditional("jer.beforeWorldTime.text", Conditional.pastWorldTime);
        pastWorldDifficulty = new Conditional("jer.pastWorldDifficulty.text", new TextModifier[] { TextModifier.orange });
        beforeWorldDifficulty = new Conditional("jer.beforeWorldDifficulty.text", Conditional.pastWorldDifficulty);
        gameDifficulty = new Conditional("jer.gameDifficulty.text", new TextModifier[] { TextModifier.orange });
        notGameDifficulty = new Conditional("jer.notGameDifficulty.text", Conditional.gameDifficulty);
        inDimension = new Conditional("jer.inDimension.text", new TextModifier[] { TextModifier.yellow });
        notInDimension = new Conditional("jer.notInDimension.text", Conditional.inDimension);
        inBiome = new Conditional("jer.inBiome.text", new TextModifier[] { TextModifier.orange });
        notInBiome = new Conditional("jer.notInBiome.text", Conditional.inBiome);
        onBlock = new Conditional("jer.onBlock.text", new TextModifier[] { TextModifier.lightRed });
        notOnBlock = new Conditional("jer.notOnBlock.text", Conditional.onBlock);
        below = new Conditional("jer.below.text", new TextModifier[] { TextModifier.darkGreen });
        above = new Conditional("jer.above.text", Conditional.below);
        playerOnline = new Conditional("jer.playerOnline.text", new TextModifier[] { TextModifier.bold });
        playerOffline = new Conditional("jer.playerOffline.text", Conditional.playerOnline);
        playerKill = new Conditional("jer.playerKill.text", new TextModifier[0]);
        notPlayerKill = new Conditional("jer.notPlayerKill.text", Conditional.playerKill);
        aboveLooting = new Conditional("jer.aboveLooting.text", new TextModifier[] { TextModifier.darkBlue });
        belowLooting = new Conditional("jer.belowLooting.text", Conditional.aboveLooting);
        killedBy = new Conditional("jer.killedBy.text", new TextModifier[] { TextModifier.darkRed });
        notKilledBy = new Conditional("jer.notKilledBy.text", Conditional.killedBy);
    }
}
