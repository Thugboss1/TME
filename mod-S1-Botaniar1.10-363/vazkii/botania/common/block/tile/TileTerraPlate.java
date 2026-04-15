// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile;

import com.google.common.base.Predicates;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.Block;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import net.minecraft.item.ItemStack;
import vazkii.botania.common.item.ModItems;
import net.minecraft.entity.item.EntityItem;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import vazkii.botania.common.network.PacketHandler;
import vazkii.botania.common.network.PacketBotaniaEffect;
import vazkii.botania.api.internal.VanillaPacketDispatcher;
import vazkii.botania.api.mana.IManaPool;
import vazkii.botania.api.mana.spark.ISparkEntity;
import vazkii.botania.api.mana.spark.SparkHelper;
import vazkii.botania.common.block.ModBlocks;
import net.minecraft.init.Blocks;
import vazkii.botania.api.lexicon.multiblock.Multiblock;
import vazkii.botania.api.lexicon.multiblock.MultiblockSet;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.ITickable;
import vazkii.botania.api.mana.spark.ISparkAttachable;

public class TileTerraPlate extends TileMod implements ISparkAttachable, ITickable
{
    public static final int MAX_MANA = 500000;
    private static final BlockPos[] LAPIS_BLOCKS;
    private static final BlockPos[] LIVINGROCK_BLOCKS;
    private static final String TAG_MANA = "mana";
    int mana;
    
    public static MultiblockSet makeMultiblockSet() {
        final Multiblock mb = new Multiblock();
        for (final BlockPos relativePos : TileTerraPlate.LAPIS_BLOCKS) {
            mb.addComponent(relativePos, Blocks.field_150368_y.func_176223_P());
        }
        for (final BlockPos relativePos : TileTerraPlate.LIVINGROCK_BLOCKS) {
            mb.addComponent(relativePos, ModBlocks.livingrock.func_176223_P());
        }
        mb.addComponent(new BlockPos(0, 1, 0), ModBlocks.terraPlate.func_176223_P());
        mb.setRenderOffset(new BlockPos(0, 1, 0));
        return mb.makeSet();
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        boolean removeMana = true;
        if (this.hasValidPlatform()) {
            final List<EntityItem> items = this.getItems();
            if (this.areItemsValid(items)) {
                removeMana = false;
                final ISparkEntity spark = this.getAttachedSpark();
                if (spark != null) {
                    final List<ISparkEntity> sparkEntities = SparkHelper.getSparksAround(this.field_145850_b, this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 0.5, this.field_174879_c.func_177952_p() + 0.5);
                    for (final ISparkEntity otherSpark : sparkEntities) {
                        if (spark == otherSpark) {
                            continue;
                        }
                        if (otherSpark.getAttachedTile() == null || !(otherSpark.getAttachedTile() instanceof IManaPool)) {
                            continue;
                        }
                        otherSpark.registerTransfer(spark);
                    }
                }
                if (this.mana > 0) {
                    VanillaPacketDispatcher.dispatchTEToNearbyPlayers(this.field_145850_b, this.field_174879_c);
                    PacketHandler.sendToNearby(this.field_145850_b, this.func_174877_v(), (IMessage)new PacketBotaniaEffect(PacketBotaniaEffect.EffectType.TERRA_PLATE, this.func_174877_v().func_177958_n(), this.func_174877_v().func_177956_o(), this.func_174877_v().func_177952_p(), new int[0]));
                }
                if (this.mana >= 500000) {
                    final EntityItem item = items.get(0);
                    for (final EntityItem otherItem : items) {
                        if (otherItem != item) {
                            otherItem.func_70106_y();
                        }
                        else {
                            item.func_92058_a(new ItemStack(ModItems.manaResource, 1, 4));
                        }
                    }
                    this.field_145850_b.func_184148_a((EntityPlayer)null, item.field_70165_t, item.field_70163_u, item.field_70161_v, ModSounds.terrasteelCraft, SoundCategory.BLOCKS, 1.0f, 1.0f);
                    this.mana = 0;
                    this.field_145850_b.func_175666_e(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c).func_177230_c());
                    VanillaPacketDispatcher.dispatchTEToNearbyPlayers(this.field_145850_b, this.field_174879_c);
                }
            }
        }
        if (removeMana) {
            this.recieveMana(-1000);
        }
    }
    
    List<EntityItem> getItems() {
        return this.field_145850_b.func_72872_a((Class)EntityItem.class, new AxisAlignedBB(this.field_174879_c, this.field_174879_c.func_177982_a(1, 1, 1)));
    }
    
    boolean areItemsValid(final List<EntityItem> items) {
        if (items.size() != 3) {
            return false;
        }
        ItemStack ingot = ItemStack.field_190927_a;
        ItemStack pearl = ItemStack.field_190927_a;
        ItemStack diamond = ItemStack.field_190927_a;
        for (final EntityItem item : items) {
            final ItemStack stack = item.func_92059_d();
            if (stack.func_77973_b() != ModItems.manaResource || stack.func_190916_E() != 1) {
                return false;
            }
            final int meta = stack.func_77952_i();
            if (meta == 0) {
                ingot = stack;
            }
            else if (meta == 1) {
                pearl = stack;
            }
            else {
                if (meta != 2) {
                    return false;
                }
                diamond = stack;
            }
        }
        return !ingot.func_190926_b() && !pearl.func_190926_b() && !diamond.func_190926_b();
    }
    
    boolean hasValidPlatform() {
        return this.checkAll(TileTerraPlate.LAPIS_BLOCKS, Blocks.field_150368_y) && this.checkAll(TileTerraPlate.LIVINGROCK_BLOCKS, ModBlocks.livingrock);
    }
    
    boolean checkAll(final BlockPos[] relPositions, final Block block) {
        for (final BlockPos position : relPositions) {
            if (!this.checkPlatform(position.func_177958_n(), position.func_177952_p(), block)) {
                return false;
            }
        }
        return true;
    }
    
    boolean checkPlatform(final int xOff, final int zOff, final Block block) {
        return this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(xOff, -1, zOff)).func_177230_c() == block;
    }
    
    @Override
    public void writePacketNBT(final NBTTagCompound cmp) {
        cmp.func_74768_a("mana", this.mana);
    }
    
    @Override
    public void readPacketNBT(final NBTTagCompound cmp) {
        this.mana = cmp.func_74762_e("mana");
    }
    
    public int getCurrentMana() {
        return this.mana;
    }
    
    public boolean isFull() {
        return this.mana >= 500000;
    }
    
    public void recieveMana(final int mana) {
        this.mana = Math.max(0, Math.min(500000, this.mana + mana));
        this.field_145850_b.func_175666_e(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c).func_177230_c());
    }
    
    public boolean canRecieveManaFromBursts() {
        return this.areItemsValid(this.getItems());
    }
    
    @Override
    public boolean canAttachSpark(final ItemStack stack) {
        return true;
    }
    
    @Override
    public void attachSpark(final ISparkEntity entity) {
    }
    
    @Override
    public ISparkEntity getAttachedSpark() {
        final List<Entity> sparks = this.field_145850_b.func_175647_a((Class)Entity.class, new AxisAlignedBB(this.field_174879_c.func_177984_a(), this.field_174879_c.func_177984_a().func_177982_a(1, 1, 1)), Predicates.instanceOf((Class)ISparkEntity.class));
        if (sparks.size() == 1) {
            final Entity e = sparks.get(0);
            return (ISparkEntity)e;
        }
        return null;
    }
    
    @Override
    public boolean areIncomingTranfersDone() {
        return !this.areItemsValid(this.getItems());
    }
    
    @Override
    public int getAvailableSpaceForMana() {
        return Math.max(0, 500000 - this.getCurrentMana());
    }
    
    static {
        LAPIS_BLOCKS = new BlockPos[] { new BlockPos(1, 0, 0), new BlockPos(-1, 0, 0), new BlockPos(0, 0, 1), new BlockPos(0, 0, -1) };
        LIVINGROCK_BLOCKS = new BlockPos[] { new BlockPos(0, 0, 0), new BlockPos(1, 0, 1), new BlockPos(1, 0, -1), new BlockPos(-1, 0, 1), new BlockPos(-1, 0, -1) };
    }
}
