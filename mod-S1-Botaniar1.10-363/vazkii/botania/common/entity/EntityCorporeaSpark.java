// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.entity;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumHand;
import net.minecraft.item.EnumDyeColor;
import vazkii.botania.common.core.helper.InventoryHelper;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.player.EntityPlayer;
import com.google.common.base.Predicates;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.Iterator;
import vazkii.botania.api.corporea.InvWithLocation;
import javax.annotation.Nonnull;
import vazkii.botania.common.item.ModItems;
import net.minecraft.util.math.RayTraceResult;
import java.util.ArrayList;
import net.minecraft.world.World;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.network.datasync.DataParameter;
import vazkii.botania.api.corporea.ICorporeaSpark;
import net.minecraft.entity.Entity;

public class EntityCorporeaSpark extends Entity implements ICorporeaSpark
{
    private static final int SCAN_RANGE = 8;
    private static final String TAG_MASTER = "master";
    private static final String TAG_NETWORK = "network";
    private static final String TAG_INVIS = "invis";
    private static final DataParameter<Boolean> MASTER;
    private static final DataParameter<Integer> NETWORK;
    private static final DataParameter<Integer> ITEM_DISPLAY_TICKS;
    private static final DataParameter<ItemStack> DISPLAY_STACK;
    private ICorporeaSpark master;
    private List<ICorporeaSpark> connections;
    private List<ICorporeaSpark> relatives;
    private boolean firstTick;
    
    public EntityCorporeaSpark(final World world) {
        super(world);
        this.connections = new ArrayList<ICorporeaSpark>();
        this.relatives = new ArrayList<ICorporeaSpark>();
        this.firstTick = true;
        this.field_70178_ae = true;
    }
    
    protected void func_70088_a() {
        this.func_70105_a(0.1f, 0.5f);
        this.field_70180_af.func_187214_a((DataParameter)EntityCorporeaSpark.MASTER, (Object)false);
        this.field_70180_af.func_187214_a((DataParameter)EntityCorporeaSpark.NETWORK, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntityCorporeaSpark.ITEM_DISPLAY_TICKS, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntityCorporeaSpark.DISPLAY_STACK, (Object)ItemStack.field_190927_a);
    }
    
    @Nonnull
    public ItemStack getPickedResult(final RayTraceResult target) {
        return this.isMaster() ? new ItemStack(ModItems.corporeaSpark, 1, 1) : new ItemStack(ModItems.corporeaSpark);
    }
    
    public boolean func_70067_L() {
        return true;
    }
    
    public void func_70071_h_() {
        super.func_70071_h_();
        if (this.field_70170_p.field_72995_K) {
            return;
        }
        final InvWithLocation inv = this.getSparkInventory();
        if (inv == null) {
            this.dropAndKill();
            return;
        }
        if (this.isMaster()) {
            this.master = this;
        }
        if (this.firstTick) {
            if (this.isMaster()) {
                this.restartNetwork();
            }
            else {
                this.findNetwork();
            }
            this.firstTick = false;
        }
        if (this.master != null && (((Entity)this.master).field_70128_L || this.master.getNetwork() != this.getNetwork())) {
            this.master = null;
        }
        final int displayTicks = this.getItemDisplayTicks();
        if (displayTicks > 0) {
            this.setItemDisplayTicks(displayTicks - 1);
        }
        else if (displayTicks < 0) {
            this.setItemDisplayTicks(displayTicks + 1);
        }
    }
    
    private void dropAndKill() {
        this.func_70099_a(new ItemStack(ModItems.corporeaSpark, 1, (int)(this.isMaster() ? 1 : 0)), 0.0f);
        this.func_70106_y();
    }
    
    public void func_70106_y() {
        super.func_70106_y();
        this.connections.remove(this);
        this.restartNetwork();
    }
    
    public void registerConnections(final ICorporeaSpark master, final ICorporeaSpark referrer, final List<ICorporeaSpark> connections) {
        this.relatives.clear();
        for (final ICorporeaSpark spark : this.getNearbySparks()) {
            if (spark != null && !connections.contains(spark) && spark.getNetwork() == this.getNetwork() && !spark.isMaster()) {
                if (((Entity)spark).field_70128_L) {
                    continue;
                }
                connections.add(spark);
                this.relatives.add(spark);
                spark.registerConnections(master, this, connections);
            }
        }
        this.master = master;
        this.connections = connections;
    }
    
    private List<ICorporeaSpark> getNearbySparks() {
        return this.field_70170_p.func_175647_a((Class)Entity.class, new AxisAlignedBB(this.field_70165_t - 8.0, this.field_70163_u - 8.0, this.field_70161_v - 8.0, this.field_70165_t + 8.0, this.field_70163_u + 8.0, this.field_70161_v + 8.0), Predicates.instanceOf((Class)ICorporeaSpark.class));
    }
    
    private void restartNetwork() {
        this.connections = new ArrayList<ICorporeaSpark>();
        this.relatives = new ArrayList<ICorporeaSpark>();
        if (this.master != null) {
            final ICorporeaSpark oldMaster = this.master;
            this.master = null;
            oldMaster.registerConnections(oldMaster, this, new ArrayList<ICorporeaSpark>());
        }
    }
    
    private void findNetwork() {
        for (final ICorporeaSpark spark : this.getNearbySparks()) {
            if (spark.getNetwork() == this.getNetwork() && !((Entity)spark).field_70128_L) {
                final ICorporeaSpark master = spark.getMaster();
                if (master != null) {
                    this.master = master;
                    this.restartNetwork();
                    break;
                }
                continue;
            }
        }
    }
    
    private static void displayRelatives(final EntityPlayer player, final List<ICorporeaSpark> checked, final ICorporeaSpark spark) {
        if (spark == null) {
            return;
        }
        final List<ICorporeaSpark> sparks = spark.getRelatives();
        if (sparks.isEmpty()) {
            EntitySpark.particleBeam(player, (Entity)spark, (Entity)spark.getMaster());
        }
        else {
            for (final ICorporeaSpark endSpark : sparks) {
                if (!checked.contains(endSpark)) {
                    EntitySpark.particleBeam(player, (Entity)spark, (Entity)endSpark);
                    checked.add(endSpark);
                    displayRelatives(player, checked, endSpark);
                }
            }
        }
    }
    
    public InvWithLocation getSparkInventory() {
        final int x = MathHelper.func_76128_c(this.field_70165_t);
        final int y = MathHelper.func_76128_c(this.field_70163_u - 1.0);
        final int z = MathHelper.func_76128_c(this.field_70161_v);
        return InventoryHelper.getInventoryWithLocation(this.field_70170_p, new BlockPos(x, y, z), EnumFacing.UP);
    }
    
    public List<ICorporeaSpark> getConnections() {
        return this.connections;
    }
    
    public List<ICorporeaSpark> getRelatives() {
        return this.relatives;
    }
    
    public void onItemExtracted(final ItemStack stack) {
        this.setItemDisplayTicks(10);
        this.setDisplayedItem(stack);
    }
    
    public void onItemsRequested(final List<ItemStack> stacks) {
        if (!stacks.isEmpty()) {
            this.setItemDisplayTicks(-10);
            this.setDisplayedItem(stacks.get(0));
        }
    }
    
    public ICorporeaSpark getMaster() {
        return this.master;
    }
    
    public void setMaster(final boolean master) {
        this.field_70180_af.func_187227_b((DataParameter)EntityCorporeaSpark.MASTER, (Object)master);
    }
    
    public boolean isMaster() {
        return (boolean)this.field_70180_af.func_187225_a((DataParameter)EntityCorporeaSpark.MASTER);
    }
    
    public void setNetwork(final EnumDyeColor network) {
        this.field_70180_af.func_187227_b((DataParameter)EntityCorporeaSpark.NETWORK, (Object)network.func_176765_a());
    }
    
    public EnumDyeColor getNetwork() {
        return EnumDyeColor.func_176764_b((int)this.field_70180_af.func_187225_a((DataParameter)EntityCorporeaSpark.NETWORK));
    }
    
    public int getItemDisplayTicks() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntityCorporeaSpark.ITEM_DISPLAY_TICKS);
    }
    
    public void setItemDisplayTicks(final int ticks) {
        this.field_70180_af.func_187227_b((DataParameter)EntityCorporeaSpark.ITEM_DISPLAY_TICKS, (Object)ticks);
    }
    
    public ItemStack getDisplayedItem() {
        return (ItemStack)this.field_70180_af.func_187225_a((DataParameter)EntityCorporeaSpark.DISPLAY_STACK);
    }
    
    public void setDisplayedItem(final ItemStack stack) {
        this.field_70180_af.func_187227_b((DataParameter)EntityCorporeaSpark.DISPLAY_STACK, (Object)stack);
    }
    
    public boolean func_184230_a(final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!this.field_70128_L && !stack.func_190926_b()) {
            if (player.field_70170_p.field_72995_K) {
                final boolean valid = stack.func_77973_b() == ModItems.twigWand || stack.func_77973_b() == ModItems.dye || stack.func_77973_b() == ModItems.phantomInk;
                if (valid) {
                    player.func_184609_a(hand);
                }
                return valid;
            }
            if (stack.func_77973_b() == ModItems.twigWand) {
                if (player.func_70093_af()) {
                    this.dropAndKill();
                    if (this.isMaster()) {
                        this.restartNetwork();
                    }
                }
                else {
                    displayRelatives(player, new ArrayList<ICorporeaSpark>(), this.master);
                }
                return true;
            }
            if (stack.func_77973_b() == ModItems.dye) {
                final int color = stack.func_77952_i();
                if (color != this.getNetwork().func_176765_a()) {
                    this.setNetwork(EnumDyeColor.func_176764_b(color));
                    if (this.isMaster()) {
                        this.restartNetwork();
                    }
                    else {
                        this.findNetwork();
                    }
                    stack.func_190918_g(1);
                    return true;
                }
            }
            else if (stack.func_77973_b() == ModItems.phantomInk) {
                this.func_82142_c(true);
                return true;
            }
        }
        return false;
    }
    
    protected void func_70037_a(@Nonnull final NBTTagCompound cmp) {
        this.setMaster(cmp.func_74767_n("master"));
        this.setNetwork(EnumDyeColor.func_176764_b(cmp.func_74762_e("network")));
        this.func_82142_c(cmp.func_74762_e("invis") == 1);
    }
    
    protected void func_70014_b(@Nonnull final NBTTagCompound cmp) {
        cmp.func_74757_a("master", this.isMaster());
        cmp.func_74768_a("network", this.getNetwork().func_176765_a());
        cmp.func_74768_a("invis", (int)(this.func_82150_aj() ? 1 : 0));
    }
    
    static {
        MASTER = EntityDataManager.func_187226_a((Class)EntityCorporeaSpark.class, DataSerializers.field_187198_h);
        NETWORK = EntityDataManager.func_187226_a((Class)EntityCorporeaSpark.class, DataSerializers.field_187192_b);
        ITEM_DISPLAY_TICKS = EntityDataManager.func_187226_a((Class)EntityCorporeaSpark.class, DataSerializers.field_187192_b);
        DISPLAY_STACK = EntityDataManager.func_187226_a((Class)EntityCorporeaSpark.class, DataSerializers.field_187196_f);
    }
}
