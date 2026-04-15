// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.addons.minecraft;

import mcp.mobius.waila.api.IWailaRegistrar;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.Item;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemRecord;
import mcp.mobius.waila.cbcore.LangUtil;
import net.minecraft.block.BlockCrops;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.tileentity.TileEntityMobSpawner;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockSilverfish;
import net.minecraft.item.ItemStack;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import net.minecraft.block.Block;
import mcp.mobius.waila.api.IWailaDataProvider;

public class HUDHandlerVanilla implements IWailaDataProvider
{
    static Block mobSpawner;
    static Block crops;
    static Block beet;
    static Block farmland;
    static Block melonStem;
    static Block pumpkinStem;
    static Block lever;
    static Block repeaterIdle;
    static Block repeaterActv;
    static Block comparatorIdl;
    static Block comparatorAct;
    static Block redstone;
    static Block jukebox;
    static Block cocoa;
    static Block netherwart;
    static Block silverfish;
    
    @Nonnull
    @Override
    public ItemStack getWailaStack(final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        final Block block = accessor.getBlock();
        if (block == HUDHandlerVanilla.silverfish && config.getConfig("vanilla.silverfish")) {
            final BlockSilverfish.EnumType type = (BlockSilverfish.EnumType)accessor.getBlockState().func_177229_b((IProperty)BlockSilverfish.field_176378_a);
            return type.func_176883_d().func_177230_c().getPickBlock(type.func_176883_d(), accessor.getMOP(), accessor.getWorld(), accessor.getPosition(), accessor.getPlayer());
        }
        if (block == HUDHandlerVanilla.crops) {
            return new ItemStack(Items.field_151015_O);
        }
        if (block == HUDHandlerVanilla.beet) {
            return new ItemStack(Items.field_185164_cV);
        }
        if (block == HUDHandlerVanilla.farmland) {
            return new ItemStack(Blocks.field_150458_ak);
        }
        return ItemStack.field_190927_a;
    }
    
    @Nonnull
    @Override
    public List<String> getWailaHead(final ItemStack itemStack, final List<String> currenttip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        final Block block = accessor.getBlock();
        if (block == HUDHandlerVanilla.mobSpawner && accessor.getTileEntity() instanceof TileEntityMobSpawner && config.getConfig("vanilla.spawntype")) {
            final String name = currenttip.get(0);
            final String mobname = ((TileEntityMobSpawner)accessor.getTileEntity()).func_145881_a().func_184994_d().func_70005_c_();
            currenttip.set(0, String.format("%s (%s)", name, mobname));
        }
        if (block == HUDHandlerVanilla.redstone) {
            final String name = currenttip.get(0).replaceFirst(String.format(" %s", accessor.getMetadata()), "");
            currenttip.set(0, name);
        }
        if (block == HUDHandlerVanilla.melonStem) {
            currenttip.set(0, TextFormatting.WHITE + I18n.func_74838_a("hud.item.melonstem"));
        }
        if (block == HUDHandlerVanilla.pumpkinStem) {
            currenttip.set(0, TextFormatting.WHITE + I18n.func_74838_a("hud.item.pumpkinstem"));
        }
        return currenttip;
    }
    
    @Nonnull
    @Override
    public List<String> getWailaBody(final ItemStack itemStack, final List<String> currenttip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
        final Block block = accessor.getBlock();
        if (config.getConfig("general.showcrop")) {
            if (BlockCrops.class.isInstance(block)) {
                addMaturityTooltip(currenttip, accessor.getMetadata() / (float)((BlockCrops)block).func_185526_g());
            }
            else if (block == HUDHandlerVanilla.melonStem || block == HUDHandlerVanilla.pumpkinStem) {
                addMaturityTooltip(currenttip, accessor.getMetadata() / 7.0f);
            }
            else if (block == HUDHandlerVanilla.cocoa) {
                addMaturityTooltip(currenttip, (accessor.getMetadata() >> 2) / 2.0f);
            }
            else if (block == HUDHandlerVanilla.netherwart) {
                addMaturityTooltip(currenttip, accessor.getMetadata() / 3.0f);
            }
        }
        if (config.getConfig("vanilla.leverstate") && block == HUDHandlerVanilla.lever) {
            final String redstoneOn = ((accessor.getMetadata() & 0x8) == 0x0) ? LangUtil.translateG("hud.msg.off", new Object[0]) : LangUtil.translateG("hud.msg.on", new Object[0]);
            currenttip.add(String.format("%s : %s", LangUtil.translateG("hud.msg.state", new Object[0]), redstoneOn));
            return currenttip;
        }
        if (config.getConfig("vanilla.repeater") && (block == HUDHandlerVanilla.repeaterIdle || block == HUDHandlerVanilla.repeaterActv)) {
            final int tick = (accessor.getMetadata() >> 2) + 1;
            if (tick == 1) {
                currenttip.add(String.format("%s : %s tick", LangUtil.translateG("hud.msg.delay", new Object[0]), tick));
            }
            else {
                currenttip.add(String.format("%s : %s ticks", LangUtil.translateG("hud.msg.delay", new Object[0]), tick));
            }
            return currenttip;
        }
        if (config.getConfig("vanilla.comparator") && (block == HUDHandlerVanilla.comparatorIdl || block == HUDHandlerVanilla.comparatorAct)) {
            final String mode = ((accessor.getMetadata() >> 2 & 0x1) == 0x0) ? LangUtil.translateG("hud.msg.comparator", new Object[0]) : LangUtil.translateG("hud.msg.substractor", new Object[0]);
            currenttip.add("Mode : " + mode);
            return currenttip;
        }
        if (config.getConfig("vanilla.redstone") && block == HUDHandlerVanilla.redstone) {
            currenttip.add(String.format("%s : %s", LangUtil.translateG("hud.msg.power", new Object[0]), accessor.getMetadata()));
            return currenttip;
        }
        if (config.getConfig("vanilla.jukebox") && block == HUDHandlerVanilla.jukebox) {
            final NBTTagCompound tag = accessor.getNBTData();
            if (tag.func_150297_b("RecordItem", 10)) {
                final Item record = new ItemStack(tag.func_74775_l("RecordItem")).func_77973_b();
                currenttip.add(LangUtil.translateG("record.nowPlaying", ((ItemRecord)record).func_150927_i()));
            }
            else {
                currenttip.add(LangUtil.translateG("hud.msg.empty", new Object[0]));
            }
        }
        return currenttip;
    }
    
    @Nonnull
    @Override
    public NBTTagCompound getNBTData(final EntityPlayerMP player, final TileEntity te, final NBTTagCompound tag, final World world, final BlockPos pos) {
        return te.func_189515_b(tag);
    }
    
    public static void register(final IWailaRegistrar registrar) {
        registrar.addConfig("VanillaMC", "vanilla.spawntype");
        registrar.addConfig("VanillaMC", "vanilla.leverstate");
        registrar.addConfig("VanillaMC", "vanilla.repeater");
        registrar.addConfig("VanillaMC", "vanilla.comparator");
        registrar.addConfig("VanillaMC", "vanilla.redstone");
        registrar.addConfig("VanillaMC", "vanilla.silverfish");
        registrar.addConfigRemote("VanillaMC", "vanilla.jukebox");
        final IWailaDataProvider provider = new HUDHandlerVanilla();
        registrar.registerStackProvider(provider, HUDHandlerVanilla.silverfish.getClass());
        registrar.registerStackProvider(provider, HUDHandlerVanilla.crops.getClass());
        registrar.registerStackProvider(provider, HUDHandlerVanilla.beet.getClass());
        registrar.registerStackProvider(provider, HUDHandlerVanilla.farmland.getClass());
        registrar.registerHeadProvider(provider, HUDHandlerVanilla.mobSpawner.getClass());
        registrar.registerHeadProvider(provider, HUDHandlerVanilla.melonStem.getClass());
        registrar.registerHeadProvider(provider, HUDHandlerVanilla.pumpkinStem.getClass());
        registrar.registerHeadProvider(provider, HUDHandlerVanilla.redstone.getClass());
        registrar.registerBodyProvider(provider, BlockCrops.class);
        registrar.registerBodyProvider(provider, HUDHandlerVanilla.melonStem.getClass());
        registrar.registerBodyProvider(provider, HUDHandlerVanilla.pumpkinStem.getClass());
        registrar.registerBodyProvider(provider, HUDHandlerVanilla.cocoa.getClass());
        registrar.registerBodyProvider(provider, HUDHandlerVanilla.netherwart.getClass());
        registrar.registerBodyProvider(provider, HUDHandlerVanilla.lever.getClass());
        registrar.registerBodyProvider(provider, HUDHandlerVanilla.repeaterIdle.getClass());
        registrar.registerBodyProvider(provider, HUDHandlerVanilla.repeaterActv.getClass());
        registrar.registerBodyProvider(provider, HUDHandlerVanilla.comparatorIdl.getClass());
        registrar.registerBodyProvider(provider, HUDHandlerVanilla.comparatorAct.getClass());
        registrar.registerBodyProvider(provider, HUDHandlerVanilla.redstone.getClass());
        registrar.registerBodyProvider(provider, HUDHandlerVanilla.jukebox.getClass());
        registrar.registerNBTProvider(provider, HUDHandlerVanilla.jukebox.getClass());
    }
    
    private static void addMaturityTooltip(final List<String> currentTip, float growthValue) {
        growthValue *= 100.0f;
        if (growthValue < 100.0f) {
            currentTip.add(LangUtil.translateG("hud.msg.growth", new Object[0]) + " : " + LangUtil.translateG("hud.msg.growth.value", (int)growthValue));
        }
        else {
            currentTip.add(LangUtil.translateG("hud.msg.growth", new Object[0]) + " : " + LangUtil.translateG("hud.msg.mature", new Object[0]));
        }
    }
    
    static {
        HUDHandlerVanilla.mobSpawner = Blocks.field_150474_ac;
        HUDHandlerVanilla.crops = Blocks.field_150464_aj;
        HUDHandlerVanilla.beet = Blocks.field_185773_cZ;
        HUDHandlerVanilla.farmland = Blocks.field_150458_ak;
        HUDHandlerVanilla.melonStem = Blocks.field_150394_bc;
        HUDHandlerVanilla.pumpkinStem = Blocks.field_150393_bb;
        HUDHandlerVanilla.lever = Blocks.field_150442_at;
        HUDHandlerVanilla.repeaterIdle = (Block)Blocks.field_150413_aR;
        HUDHandlerVanilla.repeaterActv = (Block)Blocks.field_150416_aS;
        HUDHandlerVanilla.comparatorIdl = (Block)Blocks.field_150441_bU;
        HUDHandlerVanilla.comparatorAct = (Block)Blocks.field_150455_bV;
        HUDHandlerVanilla.redstone = (Block)Blocks.field_150488_af;
        HUDHandlerVanilla.jukebox = Blocks.field_150421_aI;
        HUDHandlerVanilla.cocoa = Blocks.field_150375_by;
        HUDHandlerVanilla.netherwart = Blocks.field_150388_bm;
        HUDHandlerVanilla.silverfish = Blocks.field_150418_aU;
    }
}
