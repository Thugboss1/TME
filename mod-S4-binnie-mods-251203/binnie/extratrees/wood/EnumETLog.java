// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.wood;

import binnie.extratrees.wood.planks.VanillaPlanks;
import binnie.extratrees.wood.planks.ForestryPlanks;
import binnie.extratrees.wood.planks.ExtraTreePlanks;
import java.util.Locale;
import binnie.extratrees.wood.planks.IPlankType;
import forestry.api.arboriculture.IWoodType;

public enum EnumETLog implements IWoodType
{
    Apple("Apple", (IPlankType)ExtraTreePlanks.Apple), 
    Fig("Fig", (IPlankType)ExtraTreePlanks.Fig), 
    Butternut("Butternut", (IPlankType)ExtraTreePlanks.Butternut), 
    Whitebeam("Whitebeam", (IPlankType)ExtraTreePlanks.Whitebeam), 
    Rowan("Rowan", (IPlankType)ExtraTreePlanks.Rowan), 
    Hemlock("Hemlock", (IPlankType)ExtraTreePlanks.Hemlock), 
    Ash("Ash", (IPlankType)ExtraTreePlanks.Ash), 
    Alder("Alder", (IPlankType)ExtraTreePlanks.Alder), 
    Beech("Beech", (IPlankType)ExtraTreePlanks.Beech), 
    Hawthorn("Hawthorn", (IPlankType)ExtraTreePlanks.Hawthorn), 
    Banana("Banana", (IPlankType)ExtraTreePlanks.Banana), 
    Yew("Yew", (IPlankType)ExtraTreePlanks.Yew), 
    Cypress("Cypress", (IPlankType)ExtraTreePlanks.Cypress), 
    Fir("Fir", (IPlankType)ExtraTreePlanks.Fir), 
    Hazel("Hazel", (IPlankType)ExtraTreePlanks.Hazel), 
    Hickory("Hickory", (IPlankType)ExtraTreePlanks.Hickory), 
    Elm("Elm", (IPlankType)ExtraTreePlanks.Elm), 
    Elder("Elder", (IPlankType)ExtraTreePlanks.Elder), 
    Holly("Holly", (IPlankType)ExtraTreePlanks.Holly), 
    Hornbeam("Hornbeam", (IPlankType)ExtraTreePlanks.Hornbeam), 
    Cedar("Cedar", (IPlankType)ExtraTreePlanks.Cedar), 
    Olive("Olive", (IPlankType)ExtraTreePlanks.Olive), 
    Sweetgum("Sweetgum", (IPlankType)ExtraTreePlanks.Sweetgum), 
    Locust("Locust", (IPlankType)ExtraTreePlanks.Locust), 
    Pear("Pear", (IPlankType)ExtraTreePlanks.Pear), 
    Maclura("Maclura", (IPlankType)ExtraTreePlanks.Maclura), 
    Brazilwood("Brazilwood", (IPlankType)ExtraTreePlanks.Brazilwood), 
    Logwood("Logwood", (IPlankType)ExtraTreePlanks.Logwood), 
    Rosewood("Rosewood", (IPlankType)ExtraTreePlanks.Rosewood), 
    Purpleheart("Purpleheart", (IPlankType)ExtraTreePlanks.Purpleheart), 
    Iroko("Iroko", (IPlankType)ExtraTreePlanks.Iroko), 
    Gingko("Gingko", (IPlankType)ExtraTreePlanks.Gingko), 
    Eucalyptus("Eucalyptus", (IPlankType)ExtraTreePlanks.Eucalyptus), 
    Box("Box", (IPlankType)ExtraTreePlanks.Box), 
    Syzgium("Syzgium", (IPlankType)ExtraTreePlanks.Syzgium), 
    PinkIvory("PinkIvory", (IPlankType)ExtraTreePlanks.PinkIvory), 
    Eucalyptus2("Eucalyptus", (IPlankType)ExtraTreePlanks.Eucalyptus, false), 
    Eucalyptus3("Eucalyptus", (IPlankType)ExtraTreePlanks.Eucalyptus, false), 
    Cherry("Cherry", (IPlankType)ForestryPlanks.CHERRY, false), 
    Cinnamon("Cinnamon", (IPlankType)VanillaPlanks.JUNGLE, false);
    
    public static final EnumETLog[] VALUES;
    private final String name;
    private final String uid;
    private final IPlankType plank;
    private final boolean hasProducts;
    
    private EnumETLog(final String name, final IPlankType plank) {
        this(name, plank, true);
    }
    
    private EnumETLog(final String name, final IPlankType plank, final boolean hasProducts) {
        this.name = name;
        this.uid = name.toLowerCase(Locale.ENGLISH).replace(" ", "_");
        this.plank = plank;
        this.hasProducts = hasProducts;
    }
    
    public static EnumETLog byMetadata(int meta) {
        if (meta < 0 || meta >= EnumETLog.VALUES.length) {
            meta = 0;
        }
        return EnumETLog.VALUES[meta];
    }
    
    public boolean hasProducts() {
        return this.hasProducts;
    }
    
    public String func_176610_l() {
        return this.name().toLowerCase();
    }
    
    @Override
    public String toString() {
        return this.func_176610_l();
    }
    
    public String getDisplayName() {
        return this.name;
    }
    
    public float getHardness() {
        return 2.0f;
    }
    
    public String getHeartTexture() {
        return "extratrees:blocks/logs/" + this.uid + "_trunk";
    }
    
    public String getDoorLowerTexture() {
        return "extratrees:blocks/door.standard.lower";
    }
    
    public String getDoorUpperTexture() {
        return "extratrees:blocks/door.standard.upper";
    }
    
    public String getBarkTexture() {
        return "extratrees:blocks/logs/" + this.uid + "_bark";
    }
    
    public String getPlankTexture() {
        return this.plank.getPlankTextureName();
    }
    
    public IPlankType getPlank() {
        return this.plank;
    }
    
    public int getMetadata() {
        return this.ordinal();
    }
    
    public String getUid() {
        return this.uid;
    }
    
    static {
        VALUES = values();
    }
}
