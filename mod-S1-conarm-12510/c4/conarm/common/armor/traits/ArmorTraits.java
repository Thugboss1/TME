// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import slimeknights.tconstruct.world.entity.EntityBlueSlime;
import net.minecraft.entity.monster.EntitySlime;
import c4.conarm.lib.traits.AbstractArmorTrait;

public class ArmorTraits
{
    public static final AbstractArmorTrait aquaspeed;
    public static final AbstractArmorTrait lightweight;
    public static final AbstractArmorTrait enderport;
    public static final AbstractArmorTrait combustible;
    public static final AbstractArmorTrait absorbent;
    public static final AbstractArmorTrait magnetic;
    public static final AbstractArmorTrait magnetic2;
    public static final AbstractArmorTrait tasty;
    public static final AbstractArmorTrait baconlicious;
    public static final AbstractArmorTrait cheapskate;
    public static final AbstractArmorTrait cheap;
    public static final AbstractArmorTrait vengeful;
    public static final AbstractArmorTrait invigorating;
    public static final AbstractArmorTrait slimeyGreen;
    public static final AbstractArmorTrait slimeyBlue;
    public static final AbstractArmorTrait heavy;
    public static final AbstractArmorTrait ambitious;
    public static final AbstractArmorTrait blessed;
    public static final AbstractArmorTrait spiny;
    public static final AbstractArmorTrait mundane;
    public static final AbstractArmorTrait mundane2;
    public static final AbstractArmorTrait aridiculous;
    public static final AbstractArmorTrait petravidity;
    public static final AbstractArmorTrait superhot;
    public static final AbstractArmorTrait shielding;
    public static final AbstractArmorTrait steady;
    public static final AbstractArmorTrait skeletal;
    public static final AbstractArmorTrait calcic;
    public static final AbstractArmorTrait autoforge;
    public static final AbstractArmorTrait alien;
    public static final AbstractArmorTrait infernal;
    public static final AbstractArmorTrait subterranean;
    public static final AbstractArmorTrait dramatic;
    public static final AbstractArmorTrait indomitable;
    public static final AbstractArmorTrait prideful;
    public static final AbstractArmorTrait rough;
    public static final AbstractArmorTrait ecological;
    public static final AbstractArmorTrait duritae;
    public static final AbstractArmorTrait dense;
    public static final AbstractArmorTrait voltaic;
    public static final AbstractArmorTrait bouncy;
    public static final AbstractArmorTrait featherweight;
    
    static {
        aquaspeed = new TraitAquaspeed();
        lightweight = new TraitLightweight();
        enderport = new TraitEnderport();
        combustible = new TraitCombustible();
        absorbent = new TraitAbsorbent();
        magnetic = new TraitMagnetic(1);
        magnetic2 = new TraitMagnetic(2);
        tasty = new TraitTasty();
        baconlicious = new TraitBaconlicious();
        cheapskate = new TraitCheapskate();
        cheap = new TraitCheap();
        vengeful = new TraitVengeful();
        invigorating = new TraitInvigorating();
        slimeyGreen = new TraitSlimey("green", EntitySlime.class);
        slimeyBlue = new TraitSlimey("blue", (Class<? extends EntitySlime>)EntityBlueSlime.class);
        heavy = new TraitHeavy();
        ambitious = new TraitAmbitious();
        blessed = new TraitBlessed();
        spiny = new TraitSpiny();
        mundane = new TraitMundane(1);
        mundane2 = new TraitMundane(2);
        aridiculous = new TraitAridiculous();
        petravidity = new TraitPetravidity();
        superhot = new TraitSuperhot();
        shielding = new TraitShielding();
        steady = new TraitSteady();
        skeletal = new TraitSkeletal();
        calcic = new TraitCalcic();
        autoforge = new TraitAutoforge();
        alien = new TraitAlien();
        infernal = new TraitInfernal();
        subterranean = new TraitSubterranean();
        dramatic = new TraitDramatic();
        indomitable = new TraitIndomitable();
        prideful = new TraitPrideful();
        rough = new TraitRough();
        ecological = new TraitEcological();
        duritae = new TraitDuritosRanch();
        dense = new TraitDense();
        voltaic = new TraitVoltaic();
        bouncy = new TraitBouncy();
        featherweight = new TraitFeatherweight();
    }
}
