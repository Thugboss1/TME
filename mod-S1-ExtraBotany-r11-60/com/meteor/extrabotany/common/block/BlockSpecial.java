// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.block;

import com.meteor.extrabotany.common.core.config.ConfigHandler;
import java.util.Iterator;
import vazkii.botania.api.BotaniaAPI;
import vazkii.botania.common.item.block.ItemBlockSpecialFlower;
import com.meteor.extrabotany.ExtraBotany;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import vazkii.botania.common.block.BlockSpecialFlower;

public class BlockSpecial extends BlockSpecialFlower
{
    public void func_149666_a(final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> stacks) {
        for (final String s : ExtraBotany.subtilesForCreativeMenu) {
            stacks.add((Object)ItemBlockSpecialFlower.ofType(s));
            if (BotaniaAPI.miniFlowers.containsKey((Object)s)) {
                stacks.add((Object)ItemBlockSpecialFlower.ofType((String)BotaniaAPI.miniFlowers.get((Object)s)));
            }
        }
    }
    
    static {
        if (ConfigHandler.ENABLE_BE) {
            ExtraBotany.subtilesForCreativeMenu.add("bloodyenchantress");
        }
        if (ConfigHandler.ENABLE_SB) {
            ExtraBotany.subtilesForCreativeMenu.add("sunbless");
        }
        if (ConfigHandler.ENABLE_MB) {
            ExtraBotany.subtilesForCreativeMenu.add("moonbless");
        }
        if (ConfigHandler.ENABLE_OV) {
            ExtraBotany.subtilesForCreativeMenu.add("omniviolet");
        }
        if (ConfigHandler.ENABLE_SS) {
            ExtraBotany.subtilesForCreativeMenu.add("stonesia");
        }
        if (ConfigHandler.ENABLE_TK) {
            ExtraBotany.subtilesForCreativeMenu.add("tinkle");
        }
        if (ConfigHandler.ENABLE_BF) {
            ExtraBotany.subtilesForCreativeMenu.add("bellflower");
        }
        if (ConfigHandler.ENABLE_AF) {
            ExtraBotany.subtilesForCreativeMenu.add("annoyingflower");
        }
        if (ConfigHandler.ENABLE_SL) {
            ExtraBotany.subtilesForCreativeMenu.add("stardustlotus");
        }
        if (ConfigHandler.ENABLE_ML) {
            ExtraBotany.subtilesForCreativeMenu.add("manalinkium");
        }
        if (ConfigHandler.ENABLE_RL) {
            ExtraBotany.subtilesForCreativeMenu.add("reikarlily");
        }
        if (ConfigHandler.ENABLE_EO) {
            ExtraBotany.subtilesForCreativeMenu.add("enchantedorchid");
        }
        if (ConfigHandler.ENABLE_EW) {
            ExtraBotany.subtilesForCreativeMenu.add("edelweiss");
        }
        if (ConfigHandler.ENABLE_MT) {
            ExtraBotany.subtilesForCreativeMenu.add("mirrowtunia");
        }
        if (ConfigHandler.ENABLE_GO) {
            ExtraBotany.subtilesForCreativeMenu.add("geminiorchid");
        }
        ExtraBotany.subtilesForCreativeMenu.add("necrofleur");
    }
}
