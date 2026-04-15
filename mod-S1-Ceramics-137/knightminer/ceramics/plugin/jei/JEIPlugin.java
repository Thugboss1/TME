// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.plugin.jei;

import java.util.List;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.item.EnumDyeColor;
import java.util.ArrayList;
import knightminer.ceramics.library.Util;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import knightminer.ceramics.Ceramics;
import knightminer.ceramics.library.Config;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.IModPlugin;

@mezz.jei.api.JEIPlugin
public class JEIPlugin implements IModPlugin
{
    public void register(final IModRegistry registry) {
        if (Config.bucketEnabled) {
            registry.addIngredientInfo((Object)new ItemStack((Item)Ceramics.clayBucket), (Class)ItemStack.class, new String[] { Util.prefix("jei.bucket") });
        }
        if (Config.barrelEnabled) {
            final ArrayList<ItemStack> barrels = new ArrayList<ItemStack>();
            final ArrayList<ItemStack> extensions = new ArrayList<ItemStack>();
            barrels.add(new ItemStack(Ceramics.clayBarrel, 1, 0));
            extensions.add(new ItemStack(Ceramics.clayBarrel, 1, 1));
            for (final EnumDyeColor color : EnumDyeColor.values()) {
                barrels.add(new ItemStack(Ceramics.clayBarrelStained, 1, color.func_176765_a()));
                extensions.add(new ItemStack(Ceramics.clayBarrelStainedExtension, 1, color.func_176765_a()));
            }
            registry.addIngredientInfo((List)barrels, (Class)ItemStack.class, new String[] { I18n.func_74837_a(Util.prefix("jei.barrel.base"), new Object[] { Config.barrelClayCapacity }) });
            registry.addIngredientInfo((List)extensions, (Class)ItemStack.class, new String[] { I18n.func_74837_a(Util.prefix("jei.barrel.extension"), new Object[] { Config.barrelClayCapacity }) });
            if (Config.porcelainEnabled) {
                final ArrayList<ItemStack> porcelainBarrels = new ArrayList<ItemStack>();
                final ArrayList<ItemStack> porcelainExtensions = new ArrayList<ItemStack>();
                for (final EnumDyeColor color2 : EnumDyeColor.values()) {
                    porcelainBarrels.add(new ItemStack(Ceramics.porcelainBarrel, 1, color2.func_176765_a()));
                    porcelainExtensions.add(new ItemStack(Ceramics.porcelainBarrelExtension, 1, color2.func_176765_a()));
                }
                registry.addIngredientInfo((List)porcelainBarrels, (Class)ItemStack.class, new String[] { I18n.func_74837_a(Util.prefix("jei.barrel.porcelain.base"), new Object[] { Config.barrelPorcelainCapacity }) });
                registry.addIngredientInfo((List)porcelainExtensions, (Class)ItemStack.class, new String[] { I18n.func_74837_a(Util.prefix("jei.barrel.porcelain.extension"), new Object[] { Config.barrelPorcelainCapacity }) });
            }
        }
        if (Config.faucetEnabled) {
            registry.addIngredientInfo((Object)new ItemStack(Ceramics.faucet), (Class)ItemStack.class, new String[] { Util.prefix("jei.faucet") });
            registry.addIngredientInfo((Object)new ItemStack(Ceramics.channel), (Class)ItemStack.class, new String[] { Util.prefix("jei.channel") });
        }
    }
}
