// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.living.EnderTeleportEvent;
import net.minecraft.entity.EntityLivingBase;
import cofh.core.entity.EntityLightningBoltFake;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Vec3d;
import net.minecraft.item.ItemStack;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.io.InputStream;
import java.io.FileOutputStream;
import org.apache.logging.log4j.core.util.Loader;
import java.io.IOException;
import java.io.File;
import cofh.core.init.CoreProps;
import net.minecraft.block.Block;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.IBlockAccess;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.BlockLiquid;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import cofh.CoFHCore;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;

public class CoreUtils
{
    public static String getModName(final Item item) {
        return item.getRegistryName().func_110624_b();
    }
    
    public static EntityPlayer getClientPlayer() {
        return CoFHCore.proxy.getClientPlayer();
    }
    
    public static boolean isPlayer(final EntityPlayer player) {
        return player instanceof EntityPlayerMP;
    }
    
    public static boolean isFakePlayer(final Entity player) {
        return player instanceof FakePlayer;
    }
    
    public static boolean isOp(final EntityPlayer player) {
        return CoFHCore.proxy.isOp(player.func_70005_c_());
    }
    
    public static boolean isOp(final String playerName) {
        return CoFHCore.proxy.isOp(playerName);
    }
    
    public static boolean isClient() {
        return CoFHCore.proxy.isClient();
    }
    
    public static boolean isBlockUnbreakable(final World world, final BlockPos pos) {
        final IBlockState state = world.func_180495_p(pos);
        return state.func_177230_c() instanceof BlockLiquid || state.func_185887_b(world, pos) < 0.0f;
    }
    
    public static boolean isRedstonePowered(final World world, final BlockPos pos) {
        if (world.func_175687_A(pos) > 0) {
            return true;
        }
        for (final EnumFacing face : EnumFacing.field_82609_l) {
            final BlockPos step = pos.func_177972_a(face);
            final IBlockState state = world.func_180495_p(step);
            if (state.equals(Blocks.field_150488_af) && state.func_185911_a((IBlockAccess)world, step, EnumFacing.UP) > 0) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean isRedstonePowered(final TileEntity tile) {
        return isRedstonePowered(tile.func_145831_w(), tile.func_174877_v());
    }
    
    public static void dismantleLog(final String playerName, final Block block, final int metadata, final BlockPos pos) {
        if (CoreProps.enableDismantleLogging) {
            CoFHCore.LOG.info("Player " + playerName + " dismantled  (" + block + ":" + metadata + ") at (" + pos.func_177958_n() + "," + pos.func_177956_o() + "," + pos.func_177952_p() + ")");
        }
    }
    
    public static void copyFileUsingStream(final String source, final String dest) throws IOException {
        copyFileUsingStream(source, new File(dest));
    }
    
    public static void copyFileUsingStream(final String source, final File dest) throws IOException {
        final InputStream is = Loader.getResource(source, (ClassLoader)null).openStream();
        final OutputStream os = new FileOutputStream(dest);
        final byte[] buffer = new byte[1024];
        int length;
        while ((length = is.read(buffer)) > 0) {
            os.write(buffer, 0, length);
        }
    }
    
    public static void copyFileUsingChannel(final File source, final File dest) throws IOException {
        final FileInputStream sourceStream = new FileInputStream(source);
        final FileChannel sourceChannel = sourceStream.getChannel();
        final FileOutputStream outputStream = new FileOutputStream(dest);
        outputStream.getChannel().transferFrom(sourceChannel, 0L, sourceChannel.size());
    }
    
    public static String getSoundName(final String modId, String soundpath) {
        soundpath = soundpath.replaceAll("/", ".");
        return String.format("%s:%s", modId, soundpath);
    }
    
    public static boolean dropItemStackIntoWorld(final ItemStack stack, final World world, final Vec3d pos) {
        return dropItemStackIntoWorld(stack, world, pos, false);
    }
    
    public static boolean dropItemStackIntoWorldWithVelocity(final ItemStack stack, final World world, final BlockPos pos) {
        return dropItemStackIntoWorld(stack, world, new Vec3d((Vec3i)pos), true);
    }
    
    public static boolean dropItemStackIntoWorldWithVelocity(final ItemStack stack, final World world, final Vec3d pos) {
        return dropItemStackIntoWorld(stack, world, pos, true);
    }
    
    public static boolean dropItemStackIntoWorld(final ItemStack stack, final World world, final Vec3d pos, final boolean velocity) {
        if (stack.func_190926_b()) {
            return false;
        }
        float x2 = 0.5f;
        float y2 = 0.0f;
        float z2 = 0.5f;
        if (velocity) {
            x2 = world.field_73012_v.nextFloat() * 0.8f + 0.1f;
            y2 = world.field_73012_v.nextFloat() * 0.8f + 0.1f;
            z2 = world.field_73012_v.nextFloat() * 0.8f + 0.1f;
        }
        final EntityItem entity = new EntityItem(world, pos.field_72450_a + x2, pos.field_72448_b + y2, pos.field_72449_c + z2, stack.func_77946_l());
        if (velocity) {
            entity.field_70159_w = (float)world.field_73012_v.nextGaussian() * 0.05f;
            entity.field_70181_x = (float)world.field_73012_v.nextGaussian() * 0.05f + 0.2f;
            entity.field_70179_y = (float)world.field_73012_v.nextGaussian() * 0.05f;
        }
        else {
            entity.field_70181_x = -0.05000000074505806;
            entity.field_70159_w = 0.0;
            entity.field_70179_y = 0.0;
        }
        world.func_72838_d((Entity)entity);
        return true;
    }
    
    public static void doFakeExplosion(final World world, final double x, final double y, final double z, final boolean playSound) {
        world.func_175688_a(EnumParticleTypes.EXPLOSION_LARGE, x, y + 1.0, z, 0.0, 0.0, 0.0, new int[0]);
        if (playSound) {
            world.func_184148_a((EntityPlayer)null, x, y, z, SoundEvents.field_187539_bB, SoundCategory.BLOCKS, 1.0f, 1.0f);
        }
    }
    
    public static void doFakeLightningBolt(final World world, final double x, final double y, final double z) {
        final EntityLightningBoltFake bolt = new EntityLightningBoltFake(world, x, y, z);
        world.func_72942_c((Entity)bolt);
    }
    
    public static boolean teleportEntityTo(final Entity entity, final BlockPos pos) {
        return teleportEntityTo(entity, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
    }
    
    public static boolean teleportEntityTo(final Entity entity, final double x, final double y, final double z) {
        if (entity instanceof EntityLivingBase) {
            return teleportEntityTo((EntityLivingBase)entity, x, y, z);
        }
        entity.func_70012_b(x, y, z, entity.field_70177_z, entity.field_70125_A);
        entity.func_184185_a(SoundEvents.field_187534_aX, 1.0f, 1.0f);
        return true;
    }
    
    public static boolean teleportEntityTo(final EntityLivingBase entity, final double x, final double y, final double z) {
        final EnderTeleportEvent event = new EnderTeleportEvent(entity, x, y, z, 0.0f);
        if (MinecraftForge.EVENT_BUS.post((Event)event)) {
            return false;
        }
        entity.func_70634_a(event.getTargetX(), event.getTargetY(), event.getTargetZ());
        entity.func_184185_a(SoundEvents.field_187534_aX, 1.0f, 1.0f);
        return true;
    }
    
    public static boolean teleportEntityTo(final EntityLivingBase entity, final double x, final double y, final double z, final boolean cooldown) {
        if (cooldown) {
            final NBTTagCompound tag = entity.getEntityData();
            final long time = entity.field_70170_p.func_82737_E();
            if (tag.func_74763_f("cofh:teleport_delay") > time) {
                return false;
            }
            tag.func_74772_a("cofh:teleport_delay", time + 35L);
        }
        return teleportEntityTo(entity, x, y, z);
    }
}
