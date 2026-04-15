// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.api.crafting;

import net.minecraft.util.Tuple;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.EnumFacing;
import flaxbeard.immersivepetroleum.common.blocks.metal.TileEntityAutoLubricator;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import blusunrize.immersiveengineering.common.Config;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import blusunrize.immersiveengineering.api.tool.ChemthrowerHandler;
import net.minecraft.nbt.NBTTagCompound;
import java.util.ArrayList;
import net.minecraft.util.math.BlockPos;
import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;
import java.util.Iterator;
import java.util.Map;
import java.util.List;
import net.minecraft.tileentity.TileEntity;
import java.util.HashMap;

public class LubricatedHandler
{
    static final HashMap<Class<? extends TileEntity>, ILubricationHandler> lubricationHandlers;
    public static List<LubricatedTileInfo> lubricatedTiles;
    
    public static void registerLubricatedTile(final Class<? extends TileEntity> tileClass, final ILubricationHandler handler) {
        LubricatedHandler.lubricationHandlers.put(tileClass, handler);
    }
    
    public static ILubricationHandler getHandlerForTile(final TileEntity tile) {
        if (tile == null) {
            return null;
        }
        for (final Map.Entry<Class<? extends TileEntity>, ILubricationHandler> e : LubricatedHandler.lubricationHandlers.entrySet()) {
            if (e.getKey().isInstance(tile)) {
                return e.getValue();
            }
        }
        return null;
    }
    
    public static boolean lubricateTile(final TileEntity tile, final int ticks) {
        return lubricateTile(tile, ticks, false, -1);
    }
    
    public static boolean lubricateTile(TileEntity tile, final int ticks, final boolean additive, final int cap) {
        if (tile instanceof TileEntityMultiblockPart) {
            tile = (TileEntity)((TileEntityMultiblockPart)tile).master();
        }
        if (getHandlerForTile(tile) != null) {
            final BlockPos pos = tile.func_174877_v();
            int i = 0;
            while (i < LubricatedHandler.lubricatedTiles.size()) {
                final LubricatedTileInfo info = LubricatedHandler.lubricatedTiles.get(i);
                if (info.pos.equals((Object)pos) && info.world == tile.func_145831_w().field_73011_w.getDimension()) {
                    if (info.ticks < ticks) {
                        info.ticks = ticks;
                        return true;
                    }
                    if (additive) {
                        if (cap == -1) {
                            final LubricatedTileInfo lubricatedTileInfo = info;
                            lubricatedTileInfo.ticks += ticks;
                        }
                        else {
                            info.ticks = Math.min(cap, info.ticks + ticks);
                        }
                        return true;
                    }
                    return false;
                }
                else {
                    ++i;
                }
            }
            final LubricatedTileInfo lti = new LubricatedTileInfo(tile.func_145831_w().field_73011_w.getDimension(), tile.func_174877_v(), ticks);
            LubricatedHandler.lubricatedTiles.add(lti);
            return true;
        }
        return false;
    }
    
    static {
        lubricationHandlers = new HashMap<Class<? extends TileEntity>, ILubricationHandler>();
        LubricatedHandler.lubricatedTiles = new ArrayList<LubricatedTileInfo>();
    }
    
    public static class LubricatedTileInfo
    {
        public BlockPos pos;
        public int ticks;
        public int world;
        
        public LubricatedTileInfo(final int world, final BlockPos pos, final int ticks) {
            this.world = world;
            this.pos = pos;
            this.ticks = ticks;
        }
        
        public NBTTagCompound writeToNBT() {
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74768_a("ticks", this.ticks);
            tag.func_74768_a("x", this.pos.func_177958_n());
            tag.func_74768_a("y", this.pos.func_177956_o());
            tag.func_74768_a("z", this.pos.func_177952_p());
            tag.func_74768_a("world", this.world);
            return tag;
        }
        
        public static LubricatedTileInfo readFromNBT(final NBTTagCompound tag) {
            final int ticks = tag.func_74762_e("ticks");
            final int x = tag.func_74762_e("x");
            final int y = tag.func_74762_e("y");
            final int z = tag.func_74762_e("z");
            final int world = tag.func_74762_e("world");
            return new LubricatedTileInfo(world, new BlockPos(x, y, z), ticks);
        }
    }
    
    public static class LubricantEffect extends ChemthrowerHandler.ChemthrowerEffect
    {
        public void applyToEntity(final EntityLivingBase target, final EntityPlayer shooter, final ItemStack thrower, final Fluid fluid) {
            if (target instanceof EntityIronGolem && LubricantHandler.isValidLube(fluid)) {
                final int amount = Math.max(1, Config.IEConfig.Tools.chemthrower_consumption / LubricantHandler.getLubeAmount(fluid)) * 4 / 3;
                final PotionEffect activeSpeed = target.func_70660_b(MobEffects.field_76424_c);
                int ticksSpeed = amount;
                if (activeSpeed != null && activeSpeed.func_76458_c() <= 1) {
                    ticksSpeed = Math.min(activeSpeed.func_76459_b() + amount, 1200);
                }
                final PotionEffect activeStrength = target.func_70660_b(MobEffects.field_76420_g);
                int ticksStrength = amount;
                if (activeStrength != null && activeStrength.func_76458_c() <= 1) {
                    ticksStrength = Math.min(activeStrength.func_76459_b() + amount, 1200);
                }
                target.func_70690_d(new PotionEffect(MobEffects.field_76424_c, ticksSpeed, 1));
                target.func_70690_d(new PotionEffect(MobEffects.field_76420_g, ticksStrength, 1));
            }
        }
        
        public void applyToBlock(final World worldObj, final RayTraceResult mop, final EntityPlayer shooter, final ItemStack thrower, final Fluid fluid) {
            if (LubricantHandler.isValidLube(fluid)) {
                final int amount = Math.max(1, Config.IEConfig.Tools.chemthrower_consumption / LubricantHandler.getLubeAmount(fluid)) * 2 / 3;
                LubricatedHandler.lubricateTile(worldObj.func_175625_s(mop.func_178782_a()), amount, true, 1200);
            }
        }
    }
    
    public interface ILubricationHandler<E extends TileEntity>
    {
        TileEntity isPlacedCorrectly(final World p0, final TileEntityAutoLubricator p1, final EnumFacing p2);
        
        boolean isMachineEnabled(final World p0, final E p1);
        
        void lubricate(final World p0, final int p1, final E p2);
        
        void spawnLubricantParticles(final World p0, final TileEntityAutoLubricator p1, final EnumFacing p2, final E p3);
        
        @SideOnly(Side.CLIENT)
        void renderPipes(final World p0, final TileEntityAutoLubricator p1, final EnumFacing p2, final E p3);
        
        Tuple<BlockPos, EnumFacing> getGhostBlockPosition(final World p0, final E p1);
        
        int[] getStructureDimensions();
    }
}
