// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests;

import com.feed_the_beast.ftbquests.item.FTBQuestsItems;
import net.minecraft.item.ItemStack;
import org.apache.logging.log4j.LogManager;
import com.feed_the_beast.ftblib.lib.util.NBTUtils;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.command.ICommand;
import com.feed_the_beast.ftbquests.command.CommandFTBQuests;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import com.feed_the_beast.ftbquests.smit01.TaskTypeDisplayManager;
import com.feed_the_beast.ftbquests.quest.reward.RewardType;
import com.feed_the_beast.ftbquests.quest.task.TaskType;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import com.feed_the_beast.ftbquests.integration.customnpcs.CustomNPCsIntegration;
import com.feed_the_beast.ftbquests.integration.gamestages.GameStagesIntegration;
import com.feed_the_beast.ftbquests.integration.ftbutilities.FTBUtilitiesIntegration;
import com.feed_the_beast.ftbquests.integration.projecte.ProjectEIntegration;
import com.feed_the_beast.ftbquests.integration.buildcraft.BuildCraftIntegration;
import com.feed_the_beast.ftbquests.integration.botania.BotaniaIntegration;
import com.feed_the_beast.ftbquests.integration.ic2.IC2Integration;
import com.feed_the_beast.ftbquests.integration.kubejs.KubeJSIntegration;
import net.minecraftforge.fml.common.Loader;
import com.feed_the_beast.ftbquests.net.FTBQuestsNetHandler;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.common.SidedProxy;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "ftbquests", name = "FTB Quests", version = "1.9.0", dependencies = "required-after:ftblib@[5.4.7.2,);required-after:itemfilters;before:kubejs;after:gamestages;after:ic2;after:ftbutilities;after:botania;after:buildcraftcore;after:projecte;after:customnpcs", acceptableRemoteVersions = "*", acceptedMinecraftVersions = "[1.12.2]")
public class FTBQuests
{
    public static final String MOD_ID = "ftbquests";
    public static final String MOD_NAME = "FTB Quests";
    public static final String VERSION = "1.9.0";
    public static final Logger LOGGER;
    @Mod.Instance("ftbquests")
    public static FTBQuests MOD;
    @SidedProxy(serverSide = "com.feed_the_beast.ftbquests.FTBQuestsCommon", clientSide = "com.feed_the_beast.ftbquests.client.FTBQuestsClient")
    public static FTBQuestsCommon PROXY;
    public static final CreativeTabs TAB;
    
    @Mod.EventHandler
    public void onPreInit(final FMLPreInitializationEvent event) {
        FTBQuestsNetHandler.init();
        if (Loader.isModLoaded("kubejs")) {
            KubeJSIntegration.preInit();
        }
        if (Loader.isModLoaded("ic2")) {
            IC2Integration.preInit();
        }
        if (Loader.isModLoaded("botania")) {
            BotaniaIntegration.preInit();
        }
        if (Loader.isModLoaded("buildcraftcore")) {
            BuildCraftIntegration.preInit();
        }
        if (Loader.isModLoaded("projecte")) {
            ProjectEIntegration.preInit();
        }
        if (Loader.isModLoaded("ftbutilities")) {
            FTBUtilitiesIntegration.preInit();
        }
        if (Loader.isModLoaded("gamestages")) {
            GameStagesIntegration.preInit();
        }
        if (Loader.isModLoaded("customnpcs")) {
            CustomNPCsIntegration.preInit();
        }
        FTBQuests.PROXY.preInit();
    }
    
    @Mod.EventHandler
    public void onPostInit(final FMLPostInitializationEvent event) {
        TaskType.createRegistry();
        RewardType.createRegistry();
        TaskTypeDisplayManager.init();
    }
    
    @Mod.EventHandler
    public void onServerStarting(final FMLServerStartingEvent event) {
        event.registerServerCommand((ICommand)new CommandFTBQuests());
    }
    
    public static boolean canEdit(final EntityPlayer player) {
        return NBTUtils.getPersistedData(player, false).func_74767_n("ftbquests_editing_mode");
    }
    
    static {
        LOGGER = LogManager.getLogger("FTB Quests");
        TAB = new CreativeTabs("ftbquests") {
            public ItemStack func_78016_d() {
                return new ItemStack(FTBQuestsItems.BOOK);
            }
        };
    }
}
