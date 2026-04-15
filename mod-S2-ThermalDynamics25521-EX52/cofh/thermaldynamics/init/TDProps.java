// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.init;

import net.minecraft.creativetab.CreativeTabs;
import cofh.thermaldynamics.item.ItemCover;
import java.util.Iterator;
import cofh.thermaldynamics.block.ItemBlockDuct;
import cofh.thermaldynamics.duct.Duct;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import cofh.thermaldynamics.duct.TDDucts;
import cofh.core.util.CoreUtils;
import cofh.CoFHCore;
import cofh.core.util.TimeTracker;
import cofh.core.gui.CreativeTabCore;
import cofh.thermalfoundation.ThermalFoundation;
import cofh.thermalfoundation.init.TFProps;
import cofh.core.util.helpers.MathHelper;
import cofh.thermaldynamics.ThermalDynamics;

public class TDProps
{
    public static final int MAX_ITEMS_TRANSMITTED = 6;
    public static final int FLUID_EMPTY_UPDATE_DELAY = 96;
    public static final byte FLUID_UPDATE_DELAY = 4;
    public static final int ENDER_TRANSMIT_COST = 50;
    public static final int MAX_STUFFED_ITEMSTACKS_DROP = 30;
    public static boolean showDebugInfo;
    public static final String PATH_GFX = "thermaldynamics:textures/";
    public static float smallInnerModelScaling;
    public static float largeInnerModelScaling;
    public static boolean enableCoverCreativeTab;
    public static boolean showCoversInJEI;
    
    private TDProps() {
    }
    
    public static void preInit() {
        configCommon();
        configClient();
    }
    
    private static void configCommon() {
        final String category = "General";
        final String comment = "If TRUE, Ducts will display debug information where applicable.";
        TDProps.showDebugInfo = ThermalDynamics.CONFIG.getConfiguration().getBoolean("ShowDebugInfo", category, TDProps.showDebugInfo, comment);
    }
    
    private static void configClient() {
        String category = "Render";
        String comment = "This value affects the size of the inner duct model, such as fluids. Lower it if you experience texture z-fighting.";
        TDProps.smallInnerModelScaling = MathHelper.clamp((float)ThermalDynamics.CONFIG_CLIENT.get(category, "InnerModelScaling", 0.99, comment), 0.5f, 0.99f);
        comment = "This value affects the size of the inner duct model, such as fluids, on the large (octagonal) ducts. Lower it if you experience texture z-fighting.";
        TDProps.largeInnerModelScaling = MathHelper.clamp((float)ThermalDynamics.CONFIG_CLIENT.get(category, "LargeInnerModelScaling", 0.99, comment), 0.5f, 0.99f);
        category = "Interface";
        comment = "If TRUE, Thermal Dynamics Covers will have a Creative Tab. Does not work if \"Thermal Series\" Creative Tabs are in use.";
        TDProps.enableCoverCreativeTab = ThermalDynamics.CONFIG_CLIENT.getConfiguration().getBoolean("ItemsInCommonTab", category, TDProps.enableCoverCreativeTab, comment);
        comment = "If TRUE, Thermal Dynamics Covers will be shown in JEI.";
        TDProps.showCoversInJEI = ThermalDynamics.CONFIG_CLIENT.getConfiguration().getBoolean("CoversInJEI", category, TDProps.showCoversInJEI, comment);
        if (TFProps.useUnifiedTabs) {
            ThermalDynamics.tabCommon = ThermalFoundation.tabCommon;
            ThermalDynamics.tabItems = ThermalFoundation.tabItems;
            ThermalDynamics.tabUtils = ThermalFoundation.tabUtils;
            TFProps.initMiscTab();
            ThermalDynamics.tabCovers = ThermalFoundation.tabMisc;
        }
        else {
            ThermalDynamics.tabCommon = (CreativeTabs)new CreativeTabCore("thermaldynamics") {
                int iconIndex = 0;
                TimeTracker iconTracker = new TimeTracker();
                
                public void updateIcon() {
                    final World world = CoFHCore.proxy.getClientWorld();
                    if (CoreUtils.isClient() && this.iconTracker.hasDelayPassed(world, 80)) {
                        final int next = MathHelper.RANDOM.nextInt(TDDucts.ductList.size() - 1);
                        this.iconIndex = ((next >= this.iconIndex) ? (next + 1) : next);
                        this.iconTracker.markTime(world);
                    }
                }
                
                @SideOnly(Side.CLIENT)
                public ItemStack func_78016_d() {
                    this.updateIcon();
                    return TDDucts.getDuct(this.iconIndex).itemStack;
                }
                
                @SideOnly(Side.CLIENT)
                public void func_78018_a(final NonNullList<ItemStack> list) {
                    final NonNullList<ItemStack> stacks = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                    super.func_78018_a((NonNullList)stacks);
                    for (final Duct d : TDDucts.getSortedDucts()) {
                        list.add((Object)d.itemStack.func_77946_l());
                    }
                    for (final ItemStack item : stacks) {
                        if (!(item.func_77973_b() instanceof ItemBlockDuct)) {
                            list.add((Object)item);
                        }
                    }
                }
            };
            if (TDProps.enableCoverCreativeTab) {
                ThermalDynamics.tabCovers = (CreativeTabs)new CreativeTabCore("thermaldynamics", "Covers") {
                    int iconIndex = 0;
                    TimeTracker iconTracker = new TimeTracker();
                    
                    public void updateIcon() {
                        final World world = CoFHCore.proxy.getClientWorld();
                        if (CoreUtils.isClient() && this.iconTracker.hasDelayPassed(world, 80)) {
                            final int next = MathHelper.RANDOM.nextInt(ItemCover.getCoverList().size() - 1);
                            this.iconIndex = ((next >= this.iconIndex) ? (next + 1) : next);
                            this.iconTracker.markTime(world);
                        }
                    }
                    
                    @SideOnly(Side.CLIENT)
                    public ItemStack func_78016_d() {
                        this.updateIcon();
                        return ItemCover.getCoverList().get(this.iconIndex);
                    }
                };
            }
            ThermalDynamics.tabUtils = ThermalDynamics.tabCommon;
            ThermalDynamics.tabTools = ThermalDynamics.tabCommon;
        }
    }
    
    static {
        TDProps.showDebugInfo = false;
        TDProps.smallInnerModelScaling = 0.99f;
        TDProps.largeInnerModelScaling = 0.99f;
        TDProps.enableCoverCreativeTab = true;
        TDProps.showCoversInJEI = false;
    }
}
