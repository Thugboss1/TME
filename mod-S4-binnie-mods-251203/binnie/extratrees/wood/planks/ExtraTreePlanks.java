// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.wood.planks;

import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.texture.TextureMap;
import forestry.api.arboriculture.IWoodType;
import forestry.api.arboriculture.WoodBlockKind;
import forestry.api.arboriculture.TreeManager;
import net.minecraft.item.ItemStack;
import binnie.core.util.I18N;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import binnie.extratrees.wood.EnumETLog;
import net.minecraft.util.IStringSerializable;
import binnie.extratrees.wood.IFenceProvider;

public enum ExtraTreePlanks implements IPlankType, IFenceProvider, IStringSerializable
{
    Fir(12815444), 
    Cedar(14181940), 
    Hemlock(13088108), 
    Cypress(16169052), 
    Fig(13142058), 
    Beech(14784849), 
    Alder(12092755), 
    Hazel(13480341), 
    Hornbeam(12818528), 
    Box(16511430), 
    Butternut(15510138), 
    Hickory(14333070), 
    Whitebeam(13222585), 
    Elm(15772004), 
    Apple(6305064), 
    Yew(14722426), 
    Pear(12093805), 
    Hawthorn(13402978), 
    Rowan(13610394), 
    Elder(12489337), 
    Maclura(15970862), 
    Syzgium(15123393), 
    Brazilwood(7487063), 
    Logwood(10762028), 
    Iroko(7681024), 
    Locust(12816736), 
    Eucalyptus(16165771), 
    Purpleheart(5970991), 
    Ash(16107368), 
    Holly(16512743), 
    Olive(11578760), 
    Sweetgum(13997656), 
    Rosewood(7738624), 
    Gingko(16050106), 
    PinkIvory(15502496), 
    Banana(9466691);
    
    public static final ExtraTreePlanks[] VALUES;
    private final int color;
    private EnumETLog woodType;
    @SideOnly(Side.CLIENT)
    private TextureAtlasSprite sprite;
    
    private ExtraTreePlanks(final int color) {
        this.color = color;
    }
    
    public static void initWoodTypes() {
        ExtraTreePlanks.Fir.setWoodType(EnumETLog.Fir);
        ExtraTreePlanks.Cedar.setWoodType(EnumETLog.Cedar);
        ExtraTreePlanks.Hemlock.setWoodType(EnumETLog.Hemlock);
        ExtraTreePlanks.Cypress.setWoodType(EnumETLog.Cypress);
        ExtraTreePlanks.Fig.setWoodType(EnumETLog.Fig);
        ExtraTreePlanks.Beech.setWoodType(EnumETLog.Beech);
        ExtraTreePlanks.Alder.setWoodType(EnumETLog.Alder);
        ExtraTreePlanks.Hazel.setWoodType(EnumETLog.Hazel);
        ExtraTreePlanks.Hornbeam.setWoodType(EnumETLog.Hornbeam);
        ExtraTreePlanks.Box.setWoodType(EnumETLog.Box);
        ExtraTreePlanks.Butternut.setWoodType(EnumETLog.Butternut);
        ExtraTreePlanks.Hickory.setWoodType(EnumETLog.Hickory);
        ExtraTreePlanks.Whitebeam.setWoodType(EnumETLog.Whitebeam);
        ExtraTreePlanks.Elm.setWoodType(EnumETLog.Elm);
        ExtraTreePlanks.Apple.setWoodType(EnumETLog.Apple);
        ExtraTreePlanks.Yew.setWoodType(EnumETLog.Yew);
        ExtraTreePlanks.Pear.setWoodType(EnumETLog.Pear);
        ExtraTreePlanks.Hawthorn.setWoodType(EnumETLog.Hawthorn);
        ExtraTreePlanks.Rowan.setWoodType(EnumETLog.Rowan);
        ExtraTreePlanks.Elder.setWoodType(EnumETLog.Elder);
        ExtraTreePlanks.Maclura.setWoodType(EnumETLog.Maclura);
        ExtraTreePlanks.Syzgium.setWoodType(EnumETLog.Syzgium);
        ExtraTreePlanks.Brazilwood.setWoodType(EnumETLog.Brazilwood);
        ExtraTreePlanks.Logwood.setWoodType(EnumETLog.Logwood);
        ExtraTreePlanks.Iroko.setWoodType(EnumETLog.Iroko);
        ExtraTreePlanks.Locust.setWoodType(EnumETLog.Locust);
        ExtraTreePlanks.Eucalyptus.setWoodType(EnumETLog.Eucalyptus);
        ExtraTreePlanks.Purpleheart.setWoodType(EnumETLog.Purpleheart);
        ExtraTreePlanks.Ash.setWoodType(EnumETLog.Ash);
        ExtraTreePlanks.Holly.setWoodType(EnumETLog.Holly);
        ExtraTreePlanks.Olive.setWoodType(EnumETLog.Olive);
        ExtraTreePlanks.Sweetgum.setWoodType(EnumETLog.Sweetgum);
        ExtraTreePlanks.Rosewood.setWoodType(EnumETLog.Rosewood);
        ExtraTreePlanks.Gingko.setWoodType(EnumETLog.Gingko);
        ExtraTreePlanks.PinkIvory.setWoodType(EnumETLog.PinkIvory);
        ExtraTreePlanks.Banana.setWoodType(EnumETLog.Banana);
    }
    
    public EnumETLog getWoodType() {
        return this.woodType;
    }
    
    public void setWoodType(final EnumETLog woodType) {
        this.woodType = woodType;
    }
    
    public String func_176610_l() {
        return "block.planks." + this.toString().toLowerCase();
    }
    
    public String getDesignMaterialName() {
        return I18N.localise("extratrees.block.planks." + this.toString().toLowerCase());
    }
    
    @Override
    public String getPlankTextureName() {
        return "extratrees:blocks/planks/" + this.name();
    }
    
    @Override
    public String getDescription() {
        return I18N.localise("extratrees.block.planks." + this.toString().toLowerCase() + ".desc");
    }
    
    public int getColour() {
        return this.color;
    }
    
    public ItemStack getStack(final boolean fireproof) {
        return TreeManager.woodAccess.getStack((IWoodType)this.woodType, WoodBlockKind.PLANKS, fireproof);
    }
    
    public ItemStack getStack() {
        return this.getStack(true);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public TextureAtlasSprite getSprite() {
        return this.sprite;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerSprites(final TextureMap map) {
        this.sprite = map.func_174942_a(new ResourceLocation(this.getPlankTextureName()));
    }
    
    @Override
    public ItemStack getFence() {
        return TreeManager.woodAccess.getStack((IWoodType)this.woodType, WoodBlockKind.FENCE, false);
    }
    
    static {
        VALUES = values();
    }
}
