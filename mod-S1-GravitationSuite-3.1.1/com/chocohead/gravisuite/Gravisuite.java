// 
// Decompiled by Procyon v0.6.0
// 

package com.chocohead.gravisuite;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentString;
import ic2.core.init.Localization;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.entity.player.EntityPlayer;
import ic2.core.item.armor.jetpack.JetpackAttachmentRecipe;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import com.chocohead.gravisuite.renders.GravisuiteOverlay;
import com.chocohead.gravisuite.renders.PrettyUtil;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "gravisuite", name = "Gravitation Suite", dependencies = "required-after:ic2@[2.8.113,);", version = "3.1.1", acceptedMinecraftVersions = "[1.12,1.12.2]")
public final class Gravisuite
{
    public static final String MODID = "gravisuite";
    @Mod.Instance
    public static Gravisuite instance;
    public static Logger log;
    
    @Mod.EventHandler
    public void load(final FMLPreInitializationEvent event) {
        Gravisuite.log = event.getModLog();
        Config.loadConfig(event.getSuggestedConfigurationFile(), event.getSide().isClient());
        GraviKeys.addFlyKey();
        GS_Items.buildItems(event.getSide());
        this.registerJetpackBlacklist();
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        Recipes.addCraftingRecipes();
        if (event.getSide().isClient()) {
            new PrettyUtil();
            new GravisuiteOverlay();
        }
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        if (Config.shouldReplaceQuantum) {
            Recipes.changeQuantumRecipe();
        }
        if (event.getSide().isClient()) {
            GraviChestplateColourHandler.register();
        }
    }
    
    private void registerJetpackBlacklist() {
        JetpackAttachmentRecipe.blacklistedItems.add(GS_Items.ADVANCED_JETPACK.getInstance());
        JetpackAttachmentRecipe.blacklistedItems.add(GS_Items.ADVANCED_NANO_CHESTPLATE.getInstance());
        JetpackAttachmentRecipe.blacklistedItems.add(GS_Items.GRAVI_CHESTPLATE.getInstance());
    }
    
    public static void messagePlayer(final EntityPlayer player, final String message, final TextFormatting colour, final Object... args) {
        if (player.field_70170_p.field_72995_K) {
            ITextComponent msg;
            if (args.length > 0) {
                msg = (ITextComponent)new TextComponentTranslation(message, (Object[])getMessageComponents(args));
            }
            else {
                msg = (ITextComponent)new TextComponentString(Localization.translate(message));
            }
            PrettyUtil.mc.field_71456_v.func_146158_b().func_146227_a(msg.func_150255_a(new Style().func_150238_a(colour)));
        }
        else if (player instanceof EntityPlayerMP) {
            ITextComponent msg;
            if (args.length > 0) {
                msg = (ITextComponent)new TextComponentTranslation(message, (Object[])getMessageComponents(args));
            }
            else {
                msg = (ITextComponent)new TextComponentString(Localization.translate(message));
            }
            ((EntityPlayerMP)player).func_145747_a(msg.func_150255_a(new Style().func_150238_a(colour)));
        }
    }
    
    private static ITextComponent[] getMessageComponents(final Object... args) {
        final ITextComponent[] encodedArgs = new ITextComponent[args.length];
        for (int i = 0; i < args.length; ++i) {
            if (args[i] instanceof String && ((String)args[i]).startsWith("gravisuite.")) {
                encodedArgs[i] = (ITextComponent)new TextComponentTranslation((String)args[i], new Object[0]);
            }
            else {
                encodedArgs[i] = (ITextComponent)new TextComponentString(args[i].toString());
            }
        }
        return encodedArgs;
    }
}
