// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.item;

import net.minecraft.item.EnumRarity;
import cofh.core.render.IModelRegister;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import cofh.thermalfoundation.ThermalFoundation;
import net.minecraft.item.ItemStack;
import cofh.core.util.core.IInitializer;
import cofh.core.item.ItemMulti;

public class ItemCoin extends ItemMulti implements IInitializer
{
    public static ItemStack coinIron;
    public static ItemStack coinGold;
    public static ItemStack coinCopper;
    public static ItemStack coinTin;
    public static ItemStack coinSilver;
    public static ItemStack coinLead;
    public static ItemStack coinAluminum;
    public static ItemStack coinNickel;
    public static ItemStack coinPlatinum;
    public static ItemStack coinIridium;
    public static ItemStack coinMithril;
    public static ItemStack coinSteel;
    public static ItemStack coinElectrum;
    public static ItemStack coinInvar;
    public static ItemStack coinBronze;
    public static ItemStack coinConstantan;
    public static ItemStack coinSignalum;
    public static ItemStack coinLumium;
    public static ItemStack coinEnderium;
    
    public ItemCoin() {
        super("thermalfoundation");
        this.func_77655_b("coin");
        this.func_77637_a(ThermalFoundation.tabItems);
    }
    
    public boolean preInit() {
        ForgeRegistries.ITEMS.register(this.setRegistryName("coin"));
        ThermalFoundation.proxy.addIModelRegister((IModelRegister)this);
        ItemCoin.coinIron = this.addOreDictItem(0, "coinIron");
        ItemCoin.coinGold = this.addOreDictItem(1, "coinGold");
        ItemCoin.coinCopper = this.addOreDictItem(64, "coinCopper");
        ItemCoin.coinTin = this.addOreDictItem(65, "coinTin");
        ItemCoin.coinSilver = this.addOreDictItem(66, "coinSilver");
        ItemCoin.coinLead = this.addOreDictItem(67, "coinLead");
        ItemCoin.coinAluminum = this.addOreDictItem(68, "coinAluminum");
        ItemCoin.coinNickel = this.addOreDictItem(69, "coinNickel");
        ItemCoin.coinPlatinum = this.addOreDictItem(70, "coinPlatinum", EnumRarity.UNCOMMON);
        ItemCoin.coinIridium = this.addOreDictItem(71, "coinIridium", EnumRarity.UNCOMMON);
        ItemCoin.coinMithril = this.addOreDictItem(72, "coinMithril", EnumRarity.RARE);
        ItemCoin.coinSteel = this.addOreDictItem(96, "coinSteel");
        ItemCoin.coinElectrum = this.addOreDictItem(97, "coinElectrum");
        ItemCoin.coinInvar = this.addOreDictItem(98, "coinInvar");
        ItemCoin.coinBronze = this.addOreDictItem(99, "coinBronze");
        ItemCoin.coinConstantan = this.addOreDictItem(100, "coinConstantan");
        ItemCoin.coinSignalum = this.addOreDictItem(101, "coinSignalum", EnumRarity.UNCOMMON);
        ItemCoin.coinLumium = this.addOreDictItem(102, "coinLumium", EnumRarity.UNCOMMON);
        ItemCoin.coinEnderium = this.addOreDictItem(103, "coinEnderium", EnumRarity.RARE);
        return true;
    }
    
    public boolean initialize() {
        return true;
    }
}
