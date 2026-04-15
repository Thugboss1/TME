// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.sigil;

import java.util.List;
import WayofTime.bloodmagic.util.helper.NBTHelper;
import WayofTime.bloodmagic.core.RegistrarBloodMagicBlocks;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.util.helper.PlayerHelper;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import java.util.HashMap;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Map;
import net.minecraft.entity.Entity;
import com.google.common.base.Predicate;

public class ItemSigilPhantomBridge extends ItemSigilToggleableBase
{
    public static final Predicate<Entity> IS_PHANTOM_ACTIVE;
    public static final String[] CIRCLE7X7;
    public static final String[] CIRCLE9X9;
    public static final String[] DIAG;
    private Map<EntityPlayer, Pair<Double, Double>> prevPositionMap;
    
    public ItemSigilPhantomBridge() {
        super("phantom_bridge", 100);
        this.prevPositionMap = new HashMap<EntityPlayer, Pair<Double, Double>>();
    }
    
    @Override
    public void onSigilUpdate(final ItemStack stack, final World world, final EntityPlayer player, final int itemSlot, final boolean isSelected) {
        if (PlayerHelper.isFakePlayer(player)) {
            return;
        }
        if (!this.prevPositionMap.containsKey(player)) {
            this.prevPositionMap.put(player, (Pair<Double, Double>)Pair.of((Object)player.field_70165_t, (Object)player.field_70161_v));
        }
        if (!player.field_70122_E && !player.func_184218_aH() && !player.func_70093_af()) {
            this.prevPositionMap.put(player, (Pair<Double, Double>)Pair.of((Object)player.field_70165_t, (Object)player.field_70161_v));
            return;
        }
        int verticalOffset = -1;
        if (player.func_70093_af()) {
            --verticalOffset;
        }
        final Pair<Double, Double> prevPosition = this.prevPositionMap.get(player);
        double playerVelX = player.field_70165_t - (double)prevPosition.getLeft();
        double playerVelZ = player.field_70161_v - (double)prevPosition.getRight();
        double totalVel = Math.sqrt(playerVelX * playerVelX + playerVelZ * playerVelZ);
        if (totalVel > 2.0) {
            playerVelX = 0.0;
            playerVelZ = 0.0;
            totalVel = 0.0;
        }
        final BlockPos playerPos = player.func_180425_c();
        final int posX = playerPos.func_177958_n();
        final int posY = playerPos.func_177956_o();
        final int posZ = playerPos.func_177952_p();
        if (totalVel >= 0.0 && totalVel < 0.3) {
            circleTemplate7x7(posX, posY, posZ, verticalOffset, world);
        }
        else if (playerVelZ > -0.2 && playerVelZ < 0.2) {
            if (playerVelX > 0.4) {
                if (playerVelX > 1.0) {
                    rectangleBridge(posX, posY, posZ, verticalOffset, world, -1, 1, 7, 9);
                }
                rectangleBridge(posX, posY, posZ, verticalOffset, world, -2, 2, 1, 6);
            }
            if (playerVelX < -0.4) {
                if (playerVelX < -1.0) {
                    rectangleBridge(posX, posY, posZ, verticalOffset, world, 7, 9, -1, 1);
                }
                rectangleBridge(posX, posY, posZ, verticalOffset, world, -2, 2, -6, -1);
            }
        }
        else if (playerVelX > -0.2 && playerVelX < 0.2) {
            if (playerVelZ > 0.4) {
                if (playerVelZ > 1.0) {
                    rectangleBridge(posX, posY, posZ, verticalOffset, world, 2, 6, -2, 2);
                }
                rectangleBridge(posX, posY, posZ, verticalOffset, world, 1, 6, -2, 2);
            }
            if (playerVelZ < -0.4) {
                if (playerVelZ < -1.0) {
                    rectangleBridge(posX, posY, posZ, verticalOffset, world, -9, -7, -1, 1);
                }
                rectangleBridge(posX, posY, posZ, verticalOffset, world, -6, -1, -2, 2);
            }
        }
        else if (playerVelX > 0.2) {
            if (playerVelZ > 0.2) {
                templateReaderCustom(posX, posY, posZ, verticalOffset, world, 1, 1, ItemSigilPhantomBridge.DIAG, false, false);
            }
            else if (playerVelZ < -0.2) {
                templateReaderCustom(posX, posY, posZ, verticalOffset, world, 1, -1, ItemSigilPhantomBridge.DIAG, false, true);
            }
        }
        else if (playerVelX < -0.2) {
            if (playerVelZ > 0.2) {
                templateReaderCustom(posX, posY, posZ, verticalOffset, world, -1, 1, ItemSigilPhantomBridge.DIAG, true, true);
            }
            else if (playerVelZ < -0.2) {
                templateReaderCustom(posX, posY, posZ, verticalOffset, world, -1, -1, ItemSigilPhantomBridge.DIAG, true, false);
            }
        }
        else {
            circleTemplate9x9(posX, posY, posZ, verticalOffset, world);
        }
        this.prevPositionMap.put(player, (Pair<Double, Double>)Pair.of((Object)player.field_70165_t, (Object)player.field_70161_v));
    }
    
    private static void circleTemplate9x9(final int posX, final int posY, final int posZ, final int verticalOffset, final World world) {
        final int x = -5;
        final int z = -5;
        templateReader(posX, posY, posZ, verticalOffset, world, z, x, ItemSigilPhantomBridge.CIRCLE9X9);
    }
    
    private static void circleTemplate7x7(final int posX, final int posY, final int posZ, final int verticalOffset, final World world) {
        final int x = -4;
        final int z = -4;
        templateReader(posX, posY, posZ, verticalOffset, world, z, x, ItemSigilPhantomBridge.CIRCLE7X7);
    }
    
    private static void rectangleBridge(final int posX, final int posY, final int posZ, final int verticalOffset, final World world, final int startZ, final int endZ, final int startX, final int endX) {
        for (int z = startZ; z <= endZ; ++z) {
            for (int x = startX; x <= endX; ++x) {
                final BlockPos blockPos = new BlockPos(posX + x, posY + verticalOffset, posZ + z);
                if (world.func_175623_d(blockPos)) {
                    world.func_175656_a(blockPos, RegistrarBloodMagicBlocks.PHANTOM.func_176223_P());
                }
            }
        }
    }
    
    private static void templateReader(final int posX, final int posY, final int posZ, final int verticalOffset, final World world, final int offsetZ, final int offsetX, final String[] template) {
        templateReaderCustom(posX, posY, posZ, verticalOffset, world, offsetZ, offsetX, template, false, false);
    }
    
    private static void templateReaderCustom(final int posX, final int posY, final int posZ, final int verticalOffset, final World world, final int offsetZ, final int offsetX, final String[] template, final boolean inverted, final boolean XnZ) {
        int x = 0;
        for (final String row : template) {
            if (inverted) {
                --x;
            }
            else {
                ++x;
            }
            int z = 0;
            for (final char block : row.toCharArray()) {
                if ((inverted && !XnZ) || (XnZ && !inverted)) {
                    --z;
                }
                else {
                    ++z;
                }
                if (block == 'X') {
                    final BlockPos blockPos = new BlockPos(posX + offsetX + x, posY + verticalOffset, posZ + offsetZ + z);
                    if (world.func_175623_d(blockPos)) {
                        world.func_175656_a(blockPos, RegistrarBloodMagicBlocks.PHANTOM.func_176223_P());
                    }
                }
            }
        }
    }
    
    public static boolean isPhantomActive(final EntityPlayer entity) {
        for (int i = 0; i < entity.field_71071_by.func_70302_i_(); ++i) {
            final ItemStack stack = entity.field_71071_by.func_70301_a(i);
            if (stack.func_77973_b() instanceof ItemSigilPhantomBridge) {
                return NBTHelper.checkNBT(stack).func_77978_p().func_74767_n("activated");
            }
            if (stack.func_77973_b() instanceof ItemSigilHolding) {
                final List<ItemStack> inv = ItemSigilHolding.getInternalInventory(stack);
                for (int j = 0; j < 5; ++j) {
                    final ItemStack invStack = inv.get(j);
                    if (invStack.func_77973_b() instanceof ItemSigilPhantomBridge) {
                        return NBTHelper.checkNBT(invStack).func_77978_p().func_74767_n("activated");
                    }
                }
            }
        }
        return false;
    }
    
    static {
        IS_PHANTOM_ACTIVE = (entity -> entity instanceof EntityPlayer && isPhantomActive((EntityPlayer)entity));
        CIRCLE7X7 = new String[] { "  XXX  ", " XXXXX ", "XXXXXXX", "XXXXXXX", "XXXXXXX", " XXXXX ", "  XXX  " };
        CIRCLE9X9 = new String[] { "  XXXXX  ", " XXXXXXX ", "XXXXXXXXX", "XXXXXXXXX", "XXXXXXXXX", "XXXXXXXXX", "XXXXXXXXX", " XXXXXXX ", "  XXXXX  " };
        DIAG = new String[] { "XXX   ", "XXXX  ", "XXXXX ", " XXXXX", "  XXXX", "   XXX" };
    }
}
