// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.apparatus;

import net.minecraft.util.EnumFacing;
import net.minecraft.nbt.NBTTagCompound;
import cofh.core.gui.container.ContainerTileAugmentable;
import net.minecraft.tileentity.TileEntity;
import cofh.thermalexpansion.gui.client.apparatus.GuiCollector;
import net.minecraft.entity.player.InventoryPlayer;
import java.util.UUID;
import cofh.core.util.RegistrySocial;
import cofh.core.util.helpers.SecurityHelper;
import java.util.Iterator;
import java.util.List;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraftforge.fml.common.registry.GameRegistry;
import cofh.core.util.core.SlotConfig;
import cofh.core.util.core.SideConfig;
import net.minecraft.util.ITickable;
import cofh.api.tileentity.IInventoryConnection;

public class TileCollector extends TileApparatusBase implements IInventoryConnection, ITickable
{
    private static final int TYPE;
    public static final float[] DEFAULT_DROP_CHANCES;
    private boolean ignoreTeam;
    private boolean ignoreFriends;
    private boolean ignoreOwner;
    protected boolean augmentEntityCollection;
    
    public static void initialize() {
        TileCollector.SIDE_CONFIGS[TileCollector.TYPE] = new SideConfig();
        TileCollector.SIDE_CONFIGS[TileCollector.TYPE].numConfig = 2;
        TileCollector.SIDE_CONFIGS[TileCollector.TYPE].slotGroups = new int[][] { new int[0], new int[0] };
        TileCollector.SIDE_CONFIGS[TileCollector.TYPE].sideTypes = new int[] { 0, 4 };
        TileCollector.SIDE_CONFIGS[TileCollector.TYPE].defaultSides = new byte[] { 0, 0, 0, 0, 0, 0 };
        TileCollector.SLOT_CONFIGS[TileCollector.TYPE] = new SlotConfig();
        TileCollector.SLOT_CONFIGS[TileCollector.TYPE].allowInsertionSlot = new boolean[0];
        TileCollector.SLOT_CONFIGS[TileCollector.TYPE].allowExtractionSlot = new boolean[0];
        GameRegistry.registerTileEntity((Class)TileCollector.class, "thermalexpansion:apparatus_collector");
    }
    
    public static void config() {
        final String category = "Apparatus.Collector";
        BlockApparatus.enable[TileCollector.TYPE] = ThermalExpansion.CONFIG.get(category, "Enable", true);
    }
    
    public TileCollector() {
        this.ignoreTeam = true;
        this.ignoreFriends = true;
        this.ignoreOwner = true;
        Arrays.fill(this.inventory = new ItemStack[1], ItemStack.field_190927_a);
        this.radius = 1;
        this.depth = 1;
    }
    
    public int getType() {
        return TileCollector.TYPE;
    }
    
    @Override
    protected void activate() {
        this.collectItemsInArea();
    }
    
    private void collectItemsInArea() {
        AxisAlignedBB area = null;
        switch (this.facing) {
            case 0: {
                area = new AxisAlignedBB(this.field_174879_c.func_177982_a(-this.radius, -1 - this.depth, -this.radius), this.field_174879_c.func_177982_a(1 + this.radius, 0, 1 + this.radius));
                break;
            }
            case 1: {
                area = new AxisAlignedBB(this.field_174879_c.func_177982_a(-this.radius, 1, -this.radius), this.field_174879_c.func_177982_a(1 + this.radius, 2 + this.depth, 1 + this.radius));
                break;
            }
            case 2: {
                area = new AxisAlignedBB(this.field_174879_c.func_177982_a(-this.radius, -this.radius, -1 - this.depth), this.field_174879_c.func_177982_a(1 + this.radius, 1 + this.radius, 0));
                break;
            }
            case 3: {
                area = new AxisAlignedBB(this.field_174879_c.func_177982_a(-this.radius, -this.radius, 1), this.field_174879_c.func_177982_a(1 + this.radius, 1 + this.radius, 2 + this.depth));
                break;
            }
            case 4: {
                area = new AxisAlignedBB(this.field_174879_c.func_177982_a(-1 - this.depth, -this.radius, -this.radius), this.field_174879_c.func_177982_a(0, 1 + this.radius, 1 + this.radius));
                break;
            }
            default: {
                area = new AxisAlignedBB(this.field_174879_c.func_177982_a(1, -this.radius, -this.radius), this.field_174879_c.func_177982_a(2 + this.depth, 1 + this.radius, 1 + this.radius));
                break;
            }
        }
        final List<EntityItem> entityItems = this.field_145850_b.func_72872_a((Class)EntityItem.class, area);
        for (final EntityItem entityItem : entityItems) {
            if (!entityItem.field_70128_L) {
                if (entityItem.func_92059_d().func_190916_E() <= 0) {
                    continue;
                }
                this.stuffedItems.add(entityItem.func_92059_d());
                entityItem.field_70170_p.func_72900_e((Entity)entityItem);
            }
        }
        if (this.augmentEntityCollection) {
            final List<EntityLivingBase> entityLiving = this.field_145850_b.func_72872_a((Class)EntityLivingBase.class, area);
            for (final EntityLivingBase entity : entityLiving) {
                float[] dropChances = TileCollector.DEFAULT_DROP_CHANCES;
                if (entity instanceof EntityLiving) {
                    final EntityLiving living = (EntityLiving)entity;
                    dropChances = new float[] { living.field_82174_bp[0], living.field_82174_bp[1], living.field_184655_bs[0], living.field_184655_bs[1], living.field_184655_bs[2], living.field_184655_bs[3] };
                }
                else if (this.isSecured() && entity instanceof EntityPlayer && this.doNotCollectItemsFrom((EntityPlayer)entity)) {
                    continue;
                }
                for (int i = 0; i < 6; ++i) {
                    final EntityEquipmentSlot slot = EntityEquipmentSlot.values()[i];
                    final ItemStack equipmentInSlot = entity.func_184582_a(slot);
                    if (!equipmentInSlot.func_190926_b() && dropChances[i] >= 1.0f) {
                        this.stuffedItems.add(equipmentInSlot);
                        entity.func_184201_a(slot, ItemStack.field_190927_a);
                    }
                }
            }
        }
    }
    
    private boolean doNotCollectItemsFrom(final EntityPlayer player) {
        final String name = player.func_70005_c_();
        final UUID ownerID = this.owner.getId();
        final UUID otherID = SecurityHelper.getID(player);
        if (ownerID.equals(otherID)) {
            return this.ignoreOwner;
        }
        return this.ignoreFriends && RegistrySocial.playerHasAccess(name, this.owner);
    }
    
    public Object getGuiClient(final InventoryPlayer inventory) {
        return new GuiCollector(inventory, (TileEntity)this);
    }
    
    public Object getGuiServer(final InventoryPlayer inventory) {
        return new ContainerTileAugmentable(inventory, (TileEntity)this);
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        return super.func_189515_b(nbt);
    }
    
    @Override
    public IInventoryConnection.ConnectionType canConnectInventory(final EnumFacing from) {
        if (from != null && from.ordinal() != this.facing && this.sideCache[from.ordinal()] == 1) {
            return IInventoryConnection.ConnectionType.FORCE;
        }
        return IInventoryConnection.ConnectionType.DEFAULT;
    }
    
    static {
        TYPE = BlockApparatus.Type.COLLECTOR.getMetadata();
        DEFAULT_DROP_CHANCES = new float[] { 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f };
    }
}
