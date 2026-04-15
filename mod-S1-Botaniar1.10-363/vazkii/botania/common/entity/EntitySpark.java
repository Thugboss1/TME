// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.entity;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import vazkii.botania.common.network.PacketHandler;
import vazkii.botania.common.network.PacketBotaniaEffect;
import net.minecraftforge.items.IItemHandler;
import java.util.Iterator;
import vazkii.botania.api.mana.spark.ISparkAttachable;
import vazkii.botania.api.mana.IManaPool;
import java.util.List;
import vazkii.botania.api.mana.IManaItem;
import baubles.api.BaublesApi;
import java.util.Collection;
import java.util.ArrayList;
import gnu.trove.map.hash.TObjectIntHashMap;
import java.util.HashMap;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.api.mana.spark.SparkHelper;
import vazkii.botania.api.mana.spark.SparkUpgradeType;
import javax.annotation.Nonnull;
import vazkii.botania.common.item.ModItems;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RayTraceResult;
import java.util.Map;
import java.util.Collections;
import java.util.WeakHashMap;
import net.minecraft.world.World;
import java.util.Set;
import net.minecraft.network.datasync.DataParameter;
import vazkii.botania.api.mana.spark.ISparkEntity;
import net.minecraft.entity.Entity;

public class EntitySpark extends Entity implements ISparkEntity
{
    private static final int TRANSFER_RATE = 1000;
    private static final String TAG_UPGRADE = "upgrade";
    private static final String TAG_INVIS = "invis";
    private static final DataParameter<Integer> UPGRADE;
    private final Set<ISparkEntity> transfers;
    private int removeTransferants;
    
    public EntitySpark(final World world) {
        super(world);
        this.transfers = Collections.newSetFromMap(new WeakHashMap<ISparkEntity, Boolean>());
        this.removeTransferants = 2;
        this.field_70178_ae = true;
    }
    
    protected void func_70088_a() {
        this.func_70105_a(0.1f, 0.5f);
        this.field_70180_af.func_187214_a((DataParameter)EntitySpark.UPGRADE, (Object)0);
    }
    
    @Nonnull
    public ItemStack getPickedResult(final RayTraceResult target) {
        return new ItemStack(ModItems.spark);
    }
    
    public void func_70071_h_() {
        super.func_70071_h_();
        if (this.field_70170_p.field_72995_K) {
            return;
        }
        final ISparkAttachable tile = this.getAttachedTile();
        if (tile == null) {
            this.dropAndKill();
            return;
        }
        final SparkUpgradeType upgrade = this.getUpgrade();
        List<ISparkEntity> allSparks = null;
        if (upgrade == SparkUpgradeType.DOMINANT || upgrade == SparkUpgradeType.RECESSIVE) {
            allSparks = SparkHelper.getSparksAround(this.field_70170_p, this.field_70165_t, this.field_70163_u + this.field_70131_O / 2.0, this.field_70161_v);
        }
        final Collection<ISparkEntity> transfers = this.getTransfers();
        switch (upgrade) {
            case DISPERSIVE: {
                final List<EntityPlayer> players = SparkHelper.getEntitiesAround((Class<? extends EntityPlayer>)EntityPlayer.class, this.field_70170_p, this.field_70165_t, this.field_70163_u + this.field_70131_O / 2.0, this.field_70161_v);
                final Map<EntityPlayer, TObjectIntHashMap<ItemStack>> receivingPlayers = new HashMap<EntityPlayer, TObjectIntHashMap<ItemStack>>();
                final ItemStack input = new ItemStack(ModItems.spark);
                for (final EntityPlayer player : players) {
                    final List<ItemStack> stacks = new ArrayList<ItemStack>();
                    stacks.addAll((Collection<? extends ItemStack>)player.field_71071_by.field_70462_a);
                    stacks.addAll((Collection<? extends ItemStack>)player.field_71071_by.field_70460_b);
                    final IItemHandler baubles = (IItemHandler)BaublesApi.getBaublesHandler(player);
                    for (int i = 0; i < baubles.getSlots(); ++i) {
                        stacks.add(baubles.getStackInSlot(i));
                    }
                    for (final ItemStack stack : stacks) {
                        if (!stack.func_190926_b()) {
                            if (!(stack.func_77973_b() instanceof IManaItem)) {
                                continue;
                            }
                            final IManaItem manaItem = (IManaItem)stack.func_77973_b();
                            if (!manaItem.canReceiveManaFromItem(stack, input)) {
                                continue;
                            }
                            boolean add = false;
                            TObjectIntHashMap<ItemStack> receivingStacks;
                            if (!receivingPlayers.containsKey(player)) {
                                add = true;
                                receivingStacks = (TObjectIntHashMap<ItemStack>)new TObjectIntHashMap();
                            }
                            else {
                                receivingStacks = receivingPlayers.get(player);
                            }
                            final int recv = Math.min(this.getAttachedTile().getCurrentMana(), Math.min(1000, manaItem.getMaxMana(stack) - manaItem.getMana(stack)));
                            if (recv <= 0) {
                                continue;
                            }
                            receivingStacks.put((Object)stack, recv);
                            if (!add) {
                                continue;
                            }
                            receivingPlayers.put(player, receivingStacks);
                        }
                    }
                }
                if (!receivingPlayers.isEmpty()) {
                    final List<EntityPlayer> keys = new ArrayList<EntityPlayer>(receivingPlayers.keySet());
                    Collections.shuffle(keys);
                    final EntityPlayer player = keys.iterator().next();
                    final TObjectIntHashMap<ItemStack> items = receivingPlayers.get(player);
                    final ItemStack stack2 = items.keySet().iterator().next();
                    final int cost = items.get((Object)stack2);
                    final int manaToPut = Math.min(this.getAttachedTile().getCurrentMana(), cost);
                    ((IManaItem)stack2.func_77973_b()).addMana(stack2, manaToPut);
                    this.getAttachedTile().recieveMana(-manaToPut);
                    this.particlesTowards((Entity)player);
                    break;
                }
                break;
            }
            case DOMINANT: {
                final List<ISparkEntity> validSparks = new ArrayList<ISparkEntity>();
                for (final ISparkEntity spark : allSparks) {
                    if (spark == this) {
                        continue;
                    }
                    final SparkUpgradeType upgrade_ = spark.getUpgrade();
                    if (upgrade_ != SparkUpgradeType.NONE || !(spark.getAttachedTile() instanceof IManaPool)) {
                        continue;
                    }
                    validSparks.add(spark);
                }
                if (validSparks.size() > 0) {
                    validSparks.get(this.field_70170_p.field_73012_v.nextInt(validSparks.size())).registerTransfer(this);
                    break;
                }
                break;
            }
            case RECESSIVE: {
                for (final ISparkEntity spark2 : allSparks) {
                    if (spark2 == this) {
                        continue;
                    }
                    final SparkUpgradeType upgrade_2 = spark2.getUpgrade();
                    if (upgrade_2 == SparkUpgradeType.DOMINANT || upgrade_2 == SparkUpgradeType.RECESSIVE || upgrade_2 == SparkUpgradeType.ISOLATED) {
                        continue;
                    }
                    transfers.add(spark2);
                }
                break;
            }
        }
        if (!transfers.isEmpty()) {
            int manaTotal = Math.min(1000 * transfers.size(), tile.getCurrentMana());
            final int manaForEach = manaTotal / transfers.size();
            int manaSpent = 0;
            if (manaForEach > transfers.size()) {
                for (final ISparkEntity spark3 : transfers) {
                    if (spark3.getAttachedTile() == null || spark3.getAttachedTile().isFull() || spark3.areIncomingTransfersDone()) {
                        manaTotal -= manaForEach;
                    }
                    else {
                        final ISparkAttachable attached = spark3.getAttachedTile();
                        final int spend = Math.min(attached.getAvailableSpaceForMana(), manaForEach);
                        attached.recieveMana(spend);
                        manaSpent += spend;
                        this.particlesTowards((Entity)spark3);
                    }
                }
                tile.recieveMana(-manaSpent);
            }
        }
        if (this.removeTransferants > 0) {
            --this.removeTransferants;
        }
        this.filterTransfers();
    }
    
    private void particlesTowards(final Entity e) {
        PacketHandler.sendToNearby(this.field_70170_p, this, (IMessage)new PacketBotaniaEffect(PacketBotaniaEffect.EffectType.SPARK_MANA_FLOW, this.field_70165_t, this.field_70163_u, this.field_70161_v, new int[] { this.func_145782_y(), e.func_145782_y() }));
    }
    
    public static void particleBeam(final EntityPlayer player, final Entity e1, final Entity e2) {
        if (e1 != null && e2 != null && !e1.field_70170_p.field_72995_K) {
            PacketHandler.sendTo((EntityPlayerMP)player, (IMessage)new PacketBotaniaEffect(PacketBotaniaEffect.EffectType.SPARK_NET_INDICATOR, e1.field_70165_t, e1.field_70163_u, e1.field_70161_v, new int[] { e1.func_145782_y(), e2.func_145782_y() }));
        }
    }
    
    private void dropAndKill() {
        final SparkUpgradeType upgrade = this.getUpgrade();
        this.func_70099_a(new ItemStack(ModItems.spark), 0.0f);
        if (upgrade != SparkUpgradeType.NONE) {
            this.func_70099_a(new ItemStack(ModItems.sparkUpgrade, 1, upgrade.ordinal() - 1), 0.0f);
        }
        this.func_70106_y();
    }
    
    public boolean func_70067_L() {
        return true;
    }
    
    public boolean func_184230_a(final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!this.field_70128_L && !stack.func_190926_b()) {
            if (this.field_70170_p.field_72995_K) {
                final boolean valid = stack.func_77973_b() == ModItems.twigWand || stack.func_77973_b() == ModItems.sparkUpgrade || stack.func_77973_b() == ModItems.phantomInk;
                if (valid) {
                    player.func_184609_a(hand);
                }
                return valid;
            }
            final SparkUpgradeType upgrade = this.getUpgrade();
            if (stack.func_77973_b() == ModItems.twigWand) {
                if (player.func_70093_af()) {
                    if (upgrade != SparkUpgradeType.NONE) {
                        this.func_70099_a(new ItemStack(ModItems.sparkUpgrade, 1, upgrade.ordinal() - 1), 0.0f);
                        this.setUpgrade(SparkUpgradeType.NONE);
                        this.transfers.clear();
                        this.removeTransferants = 2;
                    }
                    else {
                        this.dropAndKill();
                    }
                    return true;
                }
                for (final ISparkEntity spark : SparkHelper.getSparksAround(this.field_70170_p, this.field_70165_t, this.field_70163_u + this.field_70131_O / 2.0, this.field_70161_v)) {
                    particleBeam(player, this, (Entity)spark);
                }
                return true;
            }
            else {
                if (stack.func_77973_b() == ModItems.sparkUpgrade && upgrade == SparkUpgradeType.NONE) {
                    final int newUpgrade = stack.func_77952_i() + 1;
                    this.setUpgrade(SparkUpgradeType.values()[newUpgrade]);
                    stack.func_190918_g(1);
                    return true;
                }
                if (stack.func_77973_b() == ModItems.phantomInk) {
                    this.func_82142_c(true);
                    return true;
                }
            }
        }
        return false;
    }
    
    protected void func_70037_a(@Nonnull final NBTTagCompound cmp) {
        this.setUpgrade(SparkUpgradeType.values()[cmp.func_74762_e("upgrade")]);
        this.func_82142_c(cmp.func_74762_e("invis") == 1);
    }
    
    protected void func_70014_b(@Nonnull final NBTTagCompound cmp) {
        cmp.func_74768_a("upgrade", this.getUpgrade().ordinal());
        cmp.func_74768_a("invis", (int)(this.func_82150_aj() ? 1 : 0));
    }
    
    public ISparkAttachable getAttachedTile() {
        final int x = MathHelper.func_76128_c(this.field_70165_t);
        final int y = MathHelper.func_76128_c(this.field_70163_u) - 1;
        final int z = MathHelper.func_76128_c(this.field_70161_v);
        final TileEntity tile = this.field_70170_p.func_175625_s(new BlockPos(x, y, z));
        if (tile != null && tile instanceof ISparkAttachable) {
            return (ISparkAttachable)tile;
        }
        return null;
    }
    
    private void filterTransfers() {
        final Iterator<ISparkEntity> iter = this.transfers.iterator();
        while (iter.hasNext()) {
            final ISparkEntity spark = iter.next();
            final SparkUpgradeType upgr = this.getUpgrade();
            final SparkUpgradeType supgr = spark.getUpgrade();
            final ISparkAttachable atile = spark.getAttachedTile();
            if (spark == this || spark.areIncomingTransfersDone() || atile == null || atile.isFull() || ((upgr != SparkUpgradeType.NONE || supgr != SparkUpgradeType.DOMINANT) && (upgr != SparkUpgradeType.RECESSIVE || (supgr != SparkUpgradeType.NONE && supgr != SparkUpgradeType.DISPERSIVE)) && atile instanceof IManaPool)) {
                iter.remove();
            }
        }
    }
    
    public Collection<ISparkEntity> getTransfers() {
        this.filterTransfers();
        return this.transfers;
    }
    
    private boolean hasTransfer(final ISparkEntity entity) {
        return this.transfers.contains(entity);
    }
    
    public void registerTransfer(final ISparkEntity entity) {
        if (this.hasTransfer(entity)) {
            return;
        }
        this.transfers.add(entity);
    }
    
    public SparkUpgradeType getUpgrade() {
        return SparkUpgradeType.values()[(int)this.field_70180_af.func_187225_a((DataParameter)EntitySpark.UPGRADE)];
    }
    
    public void setUpgrade(final SparkUpgradeType upgrade) {
        this.field_70180_af.func_187227_b((DataParameter)EntitySpark.UPGRADE, (Object)upgrade.ordinal());
    }
    
    public boolean areIncomingTransfersDone() {
        final ISparkAttachable tile = this.getAttachedTile();
        if (tile instanceof IManaPool) {
            return this.removeTransferants > 0;
        }
        return tile != null && tile.areIncomingTranfersDone();
    }
    
    static {
        UPGRADE = EntityDataManager.func_187226_a((Class)EntitySpark.class, DataSerializers.field_187192_b);
    }
}
