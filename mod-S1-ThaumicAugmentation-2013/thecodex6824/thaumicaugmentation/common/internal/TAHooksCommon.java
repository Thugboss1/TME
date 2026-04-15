// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.internal;

import thecodex6824.thaumicaugmentation.api.world.TADimensions;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import thecodex6824.thaumicaugmentation.api.event.EntityInOuterLandsEvent;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thecodex6824.thaumicaugmentation.common.network.TANetwork;
import thecodex6824.thaumicaugmentation.common.network.PacketBaubleChange;
import thecodex6824.thaumicaugmentation.common.event.AugmentEventHandler;
import javax.annotation.Nullable;
import thecodex6824.thaumicaugmentation.common.util.MorphicArmorHelper;
import thecodex6824.thaumicaugmentation.api.TAItems;
import thaumcraft.api.items.ItemsTC;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import thecodex6824.thaumicaugmentation.common.item.trait.IElytraCompat;
import baubles.api.BaubleType;
import baubles.api.cap.BaublesCapabilities;
import baubles.api.cap.IBaublesItemHandler;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.WorldServer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.ward.storage.CapabilityWardStorage;
import thecodex6824.thaumicaugmentation.api.ward.storage.IWardStorage;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class TAHooksCommon
{
    private TAHooksCommon() {
    }
    
    private static boolean hasWard(final World world, final BlockPos pos) {
        if (world != null && pos != null && world.func_72863_F() != null && world.func_175667_e(pos)) {
            final Chunk chunk = world.func_175726_f(pos);
            if (chunk != null) {
                final IWardStorage ward = (IWardStorage)chunk.getCapability((Capability)CapabilityWardStorage.WARD_STORAGE, (EnumFacing)null);
                if (ward != null) {
                    return ward.hasWard(pos);
                }
            }
        }
        return false;
    }
    
    public static float checkWardHardness(final float oldHardness, final World world, final BlockPos pos) {
        return hasWard(world, pos) ? -1.0f : oldHardness;
    }
    
    public static float checkWardResistance(final float oldResistance, final World world, final BlockPos pos) {
        return hasWard(world, pos) ? 6000000.0f : oldResistance;
    }
    
    public static int checkWardFlammability(final int oldFlammability, final IBlockAccess access, final BlockPos pos) {
        if (oldFlammability == 0) {
            return 0;
        }
        if (access instanceof World) {
            return hasWard((World)access, pos) ? 0 : oldFlammability;
        }
        return oldFlammability;
    }
    
    public static int checkWardFireEncouragement(final int oldEncouragement, final IBlockAccess access, final BlockPos pos) {
        if (oldEncouragement == 0) {
            return 0;
        }
        if (access instanceof World) {
            return hasWard((World)access, pos) ? 0 : oldEncouragement;
        }
        return oldEncouragement;
    }
    
    public static boolean checkWardRandomTick(final WorldServer world, final BlockPos pos, final IBlockState state, final Random rand) {
        return !hasWard((World)world, pos);
    }
    
    public static boolean checkWardGeneric(final World world, final BlockPos pos) {
        return !hasWard(world, pos);
    }
    
    public static void checkElytra(final ItemStack chestArmorStack, final EntityPlayerMP player) {
        final IBaublesItemHandler baubles = (IBaublesItemHandler)player.getCapability(BaublesCapabilities.CAPABILITY_BAUBLES, (EnumFacing)null);
        if (baubles != null) {
            final ItemStack stack = baubles.getStackInSlot(BaubleType.BODY.getValidSlots()[0]);
            if (stack.func_77973_b() instanceof IElytraCompat && ((IElytraCompat)stack.func_77973_b()).allowElytraFlight((EntityPlayer)player, stack)) {
                player.func_184847_M();
            }
        }
    }
    
    public static boolean updateElytraFlag(final EntityLivingBase entity, final boolean flag) {
        if (flag) {
            return true;
        }
        if (entity instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)entity;
            final IBaublesItemHandler baubles = (IBaublesItemHandler)player.getCapability(BaublesCapabilities.CAPABILITY_BAUBLES, (EnumFacing)null);
            if (baubles != null) {
                final ItemStack stack = baubles.getStackInSlot(BaubleType.BODY.getValidSlots()[0]);
                if (stack.func_77973_b() instanceof IElytraCompat) {
                    return ((IElytraCompat)stack.func_77973_b()).allowElytraFlight(player, stack);
                }
            }
        }
        return false;
    }
    
    public static ItemStack getLeftoverInfusionIngredientStack(final ItemStack input, final Object output) {
        if (output instanceof ItemStack && input.func_77973_b() != ItemsTC.primordialPearl) {
            if (((ItemStack)output).func_77973_b() == TAItems.MORPHIC_TOOL) {
                return ItemStack.field_190927_a;
            }
            if (MorphicArmorHelper.hasMorphicArmor((ItemStack)output)) {
                return ItemStack.field_190927_a;
            }
        }
        return input;
    }
    
    public static void onBaubleChanged(@Nullable final EntityLivingBase entity) {
        if (entity != null && !entity.func_130014_f_().field_72995_K) {
            AugmentEventHandler.onEquipmentChange(entity);
            final PacketBaubleChange pkt = new PacketBaubleChange(entity.func_145782_y());
            TANetwork.INSTANCE.sendToAllTracking((IMessage)pkt, (Entity)entity);
            if (entity instanceof EntityPlayerMP) {
                TANetwork.INSTANCE.sendTo((IMessage)pkt, (EntityPlayerMP)entity);
            }
        }
    }
    
    public static boolean isInOuterLands(final Entity entity) {
        final EntityInOuterLandsEvent event = new EntityInOuterLandsEvent(entity);
        MinecraftForge.EVENT_BUS.post((Event)event);
        return event.getResult() == Event.Result.ALLOW || (event.getResult() == Event.Result.DEFAULT && entity.func_130014_f_().field_73011_w.getDimension() == TADimensions.EMPTINESS.func_186068_a());
    }
    
    public static boolean shouldAllowRunicShield(final ItemStack stack) {
        return stack.hasCapability(BaublesCapabilities.CAPABILITY_ITEM_BAUBLE, (EnumFacing)null);
    }
}
