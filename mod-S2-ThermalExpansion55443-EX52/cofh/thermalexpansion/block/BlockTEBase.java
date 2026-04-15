// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block;

import cofh.core.util.CoreUtils;
import net.minecraft.client.particle.ParticleManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import codechicken.lib.render.particle.CustomParticleHandler;
import net.minecraft.world.WorldServer;
import net.minecraft.world.Explosion;
import net.minecraft.entity.Entity;
import cofh.core.block.TileAugmentableSecure;
import net.minecraft.util.math.RayTraceResult;
import cofh.core.util.helpers.ServerHelper;
import cofh.core.util.helpers.WrenchHelper;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import cofh.core.util.RayTracer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import cofh.core.util.helpers.ItemHelper;
import cofh.core.block.TileNameable;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import cofh.api.block.IConfigGui;
import cofh.core.block.BlockCoreTile;

public abstract class BlockTEBase extends BlockCoreTile implements IConfigGui
{
    protected boolean standardGui;
    protected boolean configGui;
    public static final float[] HARDNESS;
    public static final int[] RESISTANCE;
    public static final float HARDNESS_CREATIVE = -1.0f;
    public static final float RESISTANCE_CREATIVE = 1200.0f;
    
    protected BlockTEBase(final Material material) {
        super(material, "thermalexpansion");
        this.standardGui = true;
        this.configGui = false;
        this.func_149672_a(SoundType.field_185851_d);
        this.func_149647_a(ThermalExpansion.tabCommon);
    }
    
    protected BlockTEBase(final Material material, final String modName) {
        super(material, modName);
        this.standardGui = true;
        this.configGui = false;
        this.func_149672_a(SoundType.field_185851_d);
        this.func_149647_a(ThermalExpansion.tabCommon);
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase living, final ItemStack stack) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileNameable) {
            ((TileNameable)tile).setCustomName(ItemHelper.getNameFromItemStack(stack));
        }
        super.func_180633_a(world, pos, state, living, stack);
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final RayTraceResult traceResult = RayTracer.retrace(player);
        if (traceResult == null) {
            return false;
        }
        final PlayerInteractEvent event = (PlayerInteractEvent)new PlayerInteractEvent.RightClickBlock(player, hand, pos, side, traceResult.field_72307_f);
        if (MinecraftForge.EVENT_BUS.post((Event)event) || event.getResult() == Event.Result.DENY) {
            return false;
        }
        if (player.func_70093_af() && WrenchHelper.isHoldingUsableWrench(player, traceResult)) {
            if (ServerHelper.isServerWorld(world) && this.canDismantle(world, pos, state, player)) {
                this.dismantleBlock(world, pos, state, player, false);
                WrenchHelper.usedWrench(player, traceResult);
            }
            return true;
        }
        final TileNameable tile = (TileNameable)world.func_175625_s(pos);
        if (tile == null || tile.func_145837_r()) {
            return false;
        }
        if (WrenchHelper.isHoldingUsableWrench(player, traceResult)) {
            if (tile.canPlayerAccess(player)) {
                if (ServerHelper.isServerWorld(world)) {
                    tile.onWrench(player, side);
                }
                WrenchHelper.usedWrench(player, traceResult);
            }
            return true;
        }
        if (this.onBlockActivatedDelegate(world, pos, state, player, hand, side, hitX, hitY, hitZ)) {
            return true;
        }
        if (this.standardGui && ServerHelper.isServerWorld(world)) {
            return tile.openGui(player);
        }
        return this.standardGui;
    }
    
    public float func_176195_g(final IBlockState state, final World world, final BlockPos pos) {
        final TileNameable tile = (TileNameable)world.func_175625_s(pos);
        if (tile instanceof TileAugmentableSecure) {
            return ((TileAugmentableSecure)tile).isCreative ? -1.0f : BlockTEBase.HARDNESS[((TileAugmentableSecure)tile).getLevel() % BlockTEBase.HARDNESS.length];
        }
        return this.field_149782_v;
    }
    
    public float getExplosionResistance(final World world, final BlockPos pos, final Entity exploder, final Explosion explosion) {
        final TileNameable tile = (TileNameable)world.func_175625_s(pos);
        if (tile instanceof TileAugmentableSecure) {
            return ((TileAugmentableSecure)tile).isCreative ? 1200.0f : ((float)BlockTEBase.RESISTANCE[((TileAugmentableSecure)tile).getLevel() % BlockTEBase.RESISTANCE.length]);
        }
        return this.field_149781_w / 5.0f;
    }
    
    public boolean onBlockActivatedDelegate(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        return false;
    }
    
    public boolean openConfigGui(final World world, final BlockPos pos, final EnumFacing side, final EntityPlayer player) {
        final TileNameable tile = (TileNameable)world.func_175625_s(pos);
        if (tile == null || tile.func_145837_r()) {
            return false;
        }
        if (this.configGui && ServerHelper.isServerWorld(world)) {
            return tile.openConfigGui(player);
        }
        return this.configGui;
    }
    
    public boolean addLandingEffects(final IBlockState state, final WorldServer world, final BlockPos pos, final IBlockState iblockstate, final EntityLivingBase entity, final int numberOfParticles) {
        return CustomParticleHandler.handleLandingEffects(world, pos, entity, numberOfParticles);
    }
    
    @SideOnly(Side.CLIENT)
    public boolean addRunningEffects(final IBlockState state, final World world, final BlockPos pos, final Entity entity) {
        return CustomParticleHandler.handleRunningEffects(world, pos, state, entity);
    }
    
    @SideOnly(Side.CLIENT)
    public boolean addHitEffects(final IBlockState state, final World world, final RayTraceResult trace, final ParticleManager manager) {
        return CustomParticleHandler.handleHitEffects(state, world, trace, manager);
    }
    
    @SideOnly(Side.CLIENT)
    public boolean addDestroyEffects(final World world, final BlockPos pos, final ParticleManager manager) {
        return CustomParticleHandler.handleDestroyEffects(world, pos, manager);
    }
    
    public boolean canDismantle(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        final TileNameable tile = (TileNameable)world.func_175625_s(pos);
        return (!(tile instanceof TileAugmentableSecure) || !((TileAugmentableSecure)tile).isCreative || CoreUtils.isOp(player)) && super.canDismantle(world, pos, state, player);
    }
    
    static {
        HARDNESS = new float[] { 5.0f, 10.0f, 10.0f, 15.0f, 20.0f };
        RESISTANCE = new int[] { 15, 30, 30, 45, 120 };
    }
}
