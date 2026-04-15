// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany;

import net.minecraft.block.Block;
import net.minecraft.item.Item;
import com.meteor.extrabotany.common.core.config.ConfigHandler;
import com.meteor.extrabotany.common.block.ModBlocks;
import javax.annotation.Nonnull;
import com.meteor.extrabotany.common.item.ModItems;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;

public class ExtraBotanyCreativeTab extends CreativeTabs
{
    public static final ExtraBotanyCreativeTab INSTANCE;
    NonNullList<ItemStack> list;
    
    public ExtraBotanyCreativeTab() {
        super("extrabotany");
        this.func_78014_h();
        this.func_78025_a("extrabotany.png");
    }
    
    public ItemStack func_78016_d() {
        return new ItemStack(ModItems.kinggarden);
    }
    
    public boolean hasSearchBar() {
        return true;
    }
    
    public void func_78018_a(@Nonnull final NonNullList<ItemStack> list) {
        this.list = list;
        this.addBlock(ModBlocks.blockspecial);
        this.addBlock(ModBlocks.pedestal);
        this.addBlock(ModBlocks.trophy);
        this.addItem(ModItems.hammermanasteel);
        this.addItem(ModItems.hammerelementium);
        this.addItem(ModItems.hammerterrasteel);
        this.addItem(ModItems.hammerultimate);
        this.addItem(ModItems.walkingcane);
        this.addItem(ModItems.manaReader);
        this.addItem(ModItems.binder);
        this.addItem(ModItems.magicfinger);
        if (ConfigHandler.ENABLE_SHIELD) {
            this.addItem(ModItems.manasteelshield);
            this.addItem(ModItems.elementiumshield);
            this.addItem(ModItems.terrasteelshield);
        }
        this.addItem(ModItems.flyingboat);
        this.addItem(ModItems.froststar);
        this.addItem(ModItems.deathring);
        this.addItem(ModItems.walljumping);
        this.addItem(ModItems.wallrunning);
        this.addItem(ModItems.parkour);
        this.addItem(ModItems.manadriverring);
        this.addItem(ModItems.elvenking);
        this.addItem(ModItems.jingweifeather);
        this.addItem(ModItems.puredaisypendant);
        this.addItem(ModItems.supercrown);
        this.addItem(ModItems.kinggarden);
        this.addItem(ModItems.bottledflame);
        this.addItem(ModItems.bottledpixie);
        this.addItem(ModItems.bottledstar);
        this.addItem(ModItems.masterhandbag);
        this.addItem(ModItems.cosmhelm);
        this.addItem(ModItems.cosmchest);
        this.addItem(ModItems.cosmleg);
        this.addItem(ModItems.cosmboot);
        this.addItem(ModItems.cmhelm);
        this.addItem(ModItems.cmchest);
        this.addItem(ModItems.cmleg);
        this.addItem(ModItems.cmboot);
        this.addItem(ModItems.gshelm);
        this.addItem(ModItems.gschest);
        this.addItem(ModItems.gsleg);
        this.addItem(ModItems.gsboot);
        this.addItem(ModItems.swhelm);
        this.addItem(ModItems.swchest);
        this.addItem(ModItems.swleg);
        this.addItem(ModItems.swboot);
        this.addItem(ModItems.shadowkatana);
        this.addItem(ModItems.cmchestdarkened);
        if (ExtraBotany.thaumcraftLoaded) {
            this.addItem(ModItems.coshelmrevealing);
            this.addItem(ModItems.cmhelmrevealing);
        }
        this.addItem(ModItems.nightmareFuel);
        this.addItem(ModItems.spiritFuel);
        this.addItem(ModItems.material);
        this.addBlock(ModBlocks.orichalcosblock);
        this.addBlock(ModBlocks.shadowium);
        this.addBlock(ModBlocks.photonium);
        this.addItem(ModItems.friedchicken);
        this.addItem(ModItems.manadrink);
        this.addItem(ModItems.gildedmashedpotato);
        this.addItem(ModItems.candy);
        this.addItem(ModItems.candybag);
        this.addItem(ModItems.lens);
        this.addItem(ModItems.orb);
        this.addBlock(ModBlocks.chargepad);
        this.addBlock(ModBlocks.batterybox);
        this.addBlock(ModBlocks.managenerator);
        this.addBlock(ModBlocks.manaliquefying);
        this.addBlock(ModBlocks.elfjar);
        this.addBlock(ModBlocks.cocoondesire);
        this.addItem(ModItems.rewardbag);
        this.addItem(ModItems.rewardbag943);
        this.addItem(ModItems.rewardbags);
        this.addItem(ModItems.treasure);
        this.addItem(ModItems.failnaught);
        this.addItem(ModItems.camera);
        this.addItem(ModItems.excaliber);
        this.addItem(ModItems.relicshield);
        this.addItem(ModItems.spearsubspace);
        this.addItem(ModItems.silenteternity);
        this.addItem(ModItems.judahoath);
        this.addItem(ModItems.godcore);
        this.addItem(ModItems.mastermanaring);
        this.addItem(ModItems.allforone);
        this.addItem(ModItems.relics);
        this.addItem(ModItems.firstfractal);
        this.addItem(ModItems.cocktail);
        this.addItem(ModItems.infinitewine);
        this.addItem(ModItems.splashgrenade);
        this.addItem(ModItems.redscarf);
        this.addItem(ModItems.foxear);
        this.addItem(ModItems.mask);
    }
    
    private void addItem(final Item item) {
        item.func_150895_a((CreativeTabs)this, (NonNullList)this.list);
    }
    
    private void addBlock(final Block block) {
        final ItemStack stack = new ItemStack(block);
        block.func_149666_a((CreativeTabs)this, (NonNullList)this.list);
    }
    
    static {
        INSTANCE = new ExtraBotanyCreativeTab();
    }
}
