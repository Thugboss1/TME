// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import java.util.ArrayList;
import com.mojang.realmsclient.gui.ChatFormatting;
import com.google.common.collect.Lists;
import net.minecraft.client.renderer.RenderHelper;
import com.rwtema.extrautils2.gui.backend.WidgetClick;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import com.rwtema.extrautils2.gui.backend.WidgetText;
import com.rwtema.extrautils2.utils.helpers.ColorHelper;
import net.minecraft.client.renderer.GlStateManager;
import com.rwtema.extrautils2.gui.backend.DynamicGui;
import net.minecraft.client.renderer.texture.TextureManager;
import com.rwtema.extrautils2.gui.backend.IWidgetServerNetwork;
import com.rwtema.extrautils2.gui.backend.WidgetSlotItemHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemArmor;
import com.rwtema.extrautils2.gui.backend.IWidget;
import com.rwtema.extrautils2.utils.Lang;
import com.rwtema.extrautils2.gui.backend.WidgetTextData;
import net.minecraft.tileentity.TileEntity;
import com.rwtema.extrautils2.gui.backend.DynamicContainerTile;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.item.EntityMinecartChest;
import net.minecraftforge.items.ItemStackHandler;
import com.rwtema.extrautils2.gui.backend.DynamicContainer;
import com.rwtema.extrautils2.ExtraUtils2;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.backend.XUBlock;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTBase;
import com.rwtema.extrautils2.utils.helpers.NBTHelper;
import net.minecraft.nbt.NBTTagCompound;
import java.util.UUID;
import net.minecraft.util.StringUtils;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import java.util.Iterator;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.items.wrapper.InvWrapper;
import com.rwtema.extrautils2.itemhandler.EmptyHandlerModifiable;
import com.rwtema.extrautils2.itemhandler.ConcatFixedLength;
import net.minecraft.entity.Entity;
import net.minecraft.inventory.EntityEquipmentSlot;
import javax.annotation.Nonnull;
import com.rwtema.extrautils2.utils.datastructures.ArrayAccess;
import java.util.List;
import com.rwtema.extrautils2.compatibility.CompatHelper;
import com.rwtema.extrautils2.itemhandler.SingleStackHandlerBase;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.entity.player.EntityPlayerMP;
import com.rwtema.extrautils2.utils.helpers.PlayerHelper;
import com.rwtema.extrautils2.utils.ItemStackNonNull;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.itemhandler.IItemHandlerModifiableCompat;
import net.minecraftforge.items.IItemHandler;
import gnu.trove.set.hash.TIntHashSet;
import com.mojang.authlib.GameProfile;
import net.minecraftforge.items.IItemHandlerModifiable;
import com.rwtema.extrautils2.gui.backend.IDynamicHandler;

public class TilePlayerChest extends TilePower implements IDynamicHandler
{
    private static final int[] col;
    public IItemHandlerModifiable PLAYER_HANDLER;
    GameProfile profile;
    TIntHashSet extractable;
    TIntHashSet insertable;
    IItemHandler[] playerInvHandlers;
    
    public TilePlayerChest() {
        this.extractable = new TIntHashSet();
        this.insertable = new TIntHashSet();
        (this.playerInvHandlers = new IItemHandler[6])[0] = (IItemHandler)new IItemHandlerModifiableCompat() {
            @Override
            public void setStackInSlot(final int slot, @ItemStackNonNull final ItemStack stack) {
                final EntityPlayerMP ownerPlayer = TilePlayerChest.this.getOwnerPlayer();
                if (ownerPlayer != null) {
                    ownerPlayer.field_71071_by.func_70299_a(slot, stack);
                    PlayerHelper.syncInventory(ownerPlayer);
                }
            }
            
            public int getSlots() {
                return 36;
            }
            
            @ItemStackNonNull
            public ItemStack getStackInSlot(final int slot) {
                return TilePlayerChest.this.getTarget().getStackInSlot(slot);
            }
            
            @ItemStackNonNull
            public ItemStack insertItem(final int slot, @ItemStackNonNull final ItemStack stack, final boolean simulate) {
                if (simulate) {
                    return TilePlayerChest.this.getTarget().insertItem(slot, stack, true);
                }
                final EntityPlayerMP ownerPlayer = TilePlayerChest.this.getOwnerPlayer();
                if (ownerPlayer == null) {
                    return stack;
                }
                final ItemStack itemStack = TilePlayerChest.this.getTarget().insertItem(slot, stack, false);
                if (itemStack != stack) {
                    PlayerHelper.syncInventory(ownerPlayer);
                }
                return itemStack;
            }
            
            @ItemStackNonNull
            public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
                if (simulate) {
                    return TilePlayerChest.this.getTarget().extractItem(slot, amount, true);
                }
                final EntityPlayerMP ownerPlayer = TilePlayerChest.this.getOwnerPlayer();
                if (ownerPlayer == null) {
                    return StackHelper.empty();
                }
                final ItemStack itemStack = TilePlayerChest.this.getTarget().extractItem(slot, amount, false);
                if (StackHelper.isNonNull(itemStack)) {
                    PlayerHelper.syncInventory(ownerPlayer);
                }
                return itemStack;
            }
        };
        for (int i = 0; i < 4; ++i) {
            final int finalI = i;
            this.playerInvHandlers[i + 1] = (IItemHandler)new SingleStackHandlerBase() {
                @ItemStackNonNull
                @Override
                public ItemStack getStack() {
                    final EntityPlayerMP ownerPlayer = TilePlayerChest.this.getOwnerPlayer();
                    if (ownerPlayer == null) {
                        return StackHelper.empty();
                    }
                    return CompatHelper.getArray10List11((List<ItemStack>)ownerPlayer.field_71071_by.field_70460_b).get(3 - finalI);
                }
                
                @Override
                public void setStack(@ItemStackNonNull final ItemStack stack) {
                    final EntityPlayerMP ownerPlayer = TilePlayerChest.this.getOwnerPlayer();
                    if (ownerPlayer == null) {
                        return;
                    }
                    final ArrayAccess<ItemStack> arrayAccess = CompatHelper.getArray10List11((List<ItemStack>)ownerPlayer.field_71071_by.field_70460_b);
                    if (!ItemStack.func_77989_b(stack, (ItemStack)arrayAccess.get(3 - finalI))) {
                        arrayAccess.set(3 - finalI, stack);
                        PlayerHelper.syncInventory(ownerPlayer);
                    }
                }
                
                @Override
                protected int getStackLimit(@Nonnull final ItemStack stack) {
                    if (StackHelper.isNull(stack)) {
                        return 0;
                    }
                    final EntityPlayerMP ownerPlayer = TilePlayerChest.this.getOwnerPlayer();
                    return (ownerPlayer != null && stack.func_77973_b().isValidArmor(stack, EntityEquipmentSlot.values()[5 - finalI], (Entity)ownerPlayer)) ? 1 : 0;
                }
            };
        }
        this.playerInvHandlers[5] = (IItemHandler)new IItemHandlerModifiableCompat() {
            @Override
            public void setStackInSlot(final int slot, @ItemStackNonNull final ItemStack stack) {
            }
            
            public int getSlots() {
                return 1;
            }
            
            @Nonnull
            public ItemStack getStackInSlot(final int slot) {
                final EntityPlayerMP ownerPlayer = TilePlayerChest.this.getOwnerPlayer();
                return (ownerPlayer != null) ? CompatHelper.getArray10List11((List<ItemStack>)ownerPlayer.field_71071_by.field_184439_c).get(0) : StackHelper.empty();
            }
            
            @ItemStackNonNull
            public ItemStack insertItem(final int slot, @ItemStackNonNull final ItemStack stack, final boolean simulate) {
                if (simulate) {
                    return TilePlayerChest.this.getTarget().insertItem(slot, stack, true);
                }
                final EntityPlayerMP ownerPlayer = TilePlayerChest.this.getOwnerPlayer();
                if (ownerPlayer == null) {
                    return stack;
                }
                final ItemStack itemStack = TilePlayerChest.this.getTarget().insertItem(slot, stack, false);
                if (itemStack != stack) {
                    PlayerHelper.syncInventory(ownerPlayer);
                }
                return itemStack;
            }
            
            @ItemStackNonNull
            public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
                if (simulate) {
                    return TilePlayerChest.this.getTarget().extractItem(slot, amount, true);
                }
                final EntityPlayerMP ownerPlayer = TilePlayerChest.this.getOwnerPlayer();
                if (ownerPlayer == null) {
                    return StackHelper.empty();
                }
                final ItemStack itemStack = TilePlayerChest.this.getTarget().extractItem(slot, amount, false);
                if (StackHelper.isNonNull(itemStack)) {
                    PlayerHelper.syncInventory(ownerPlayer);
                }
                return itemStack;
            }
        };
        this.PLAYER_HANDLER = (IItemHandlerModifiable)new ConcatFixedLength(this.playerInvHandlers) {
            @ItemStackNonNull
            @Override
            public ItemStack insertItem(final int slot, @ItemStackNonNull final ItemStack stack, final boolean simulate) {
                if (!TilePlayerChest.this.insertable.contains(slot)) {
                    return stack;
                }
                return super.insertItem(slot, stack, simulate);
            }
            
            @ItemStackNonNull
            @Override
            public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
                if (!TilePlayerChest.this.extractable.contains(slot)) {
                    return StackHelper.empty();
                }
                return super.extractItem(slot, amount, simulate);
            }
        };
    }
    
    public IItemHandlerModifiable getTarget() {
        final EntityPlayerMP target = this.getOwnerPlayer();
        if (target == null) {
            return (IItemHandlerModifiable)EmptyHandlerModifiable.INSTANCE;
        }
        return (IItemHandlerModifiable)new InvWrapper((IInventory)target.field_71071_by);
    }
    
    @Nullable
    public EntityPlayerMP getOwnerPlayer() {
        if (this.profile == null || this.field_145850_b == null || this.field_145850_b.field_72995_K || !this.active) {
            return null;
        }
        EntityPlayerMP target = null;
        final MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
        if (server != null) {
            for (final EntityPlayerMP playerMP : server.func_184103_al().func_181057_v()) {
                if (this.profile.equals((Object)playerMP.func_146103_bH())) {
                    if (playerMP.field_70128_L) {
                        return null;
                    }
                    target = playerMP;
                }
            }
        }
        return target;
    }
    
    @Override
    public IItemHandler getItemHandler(final EnumFacing facing) {
        return (IItemHandler)this.PLAYER_HANDLER;
    }
    
    @Override
    public void onPowerChanged() {
        this.markForUpdate();
    }
    
    @Override
    public void addToDescriptionPacket(final XUPacketBuffer packet) {
        super.addToDescriptionPacket(packet);
        if (this.profile != null) {
            final String name = this.profile.getName();
            packet.writeString(name);
        }
        else {
            packet.writeShort(0);
        }
    }
    
    @Override
    public void handleDescriptionPacket(final XUPacketBuffer packet) {
        super.handleDescriptionPacket(packet);
        final String s = packet.readString();
        if (StringUtils.func_151246_b(s)) {
            this.profile = null;
        }
        else {
            this.profile = new GameProfile((UUID)null, s);
        }
    }
    
    @Override
    public float getPower() {
        return 4.0f;
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        super.func_189515_b(compound);
        if (this.profile != null) {
            compound.func_74782_a("Owner", (NBTBase)NBTHelper.proifleToNBT(this.profile));
        }
        compound.func_74783_a("InsertSlots", this.insertable.toArray());
        compound.func_74783_a("ExtractSlots", this.extractable.toArray());
        return compound;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        this.profile = NBTHelper.profileFromNBT(compound.func_74775_l("Owner"));
        this.insertable.addAll(compound.func_74759_k("InsertSlots"));
        this.extractable.addAll(compound.func_74759_k("ExtractSlots"));
    }
    
    @Override
    public void onBlockPlacedBy(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack, final XUBlock xuBlock) {
        super.onBlockPlacedBy(worldIn, pos, state, placer, stack, xuBlock);
        if (placer instanceof EntityPlayer) {
            if (PlayerHelper.isPlayerReal((EntityPlayer)placer)) {
                this.profile = ((EntityPlayer)placer).func_146103_bH();
            }
            else {
                this.profile = null;
            }
        }
    }
    
    @Override
    public boolean onBlockActivated(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (!worldIn.field_72995_K) {
            if (ExtraUtils2.deobf_folder && ExtraUtils2.proxy.isAltSneaking(playerIn)) {
                this.openGUI(playerIn, 2);
                return true;
            }
            final EntityPlayerMP ownerPlayer = this.getOwnerPlayer();
            if (ownerPlayer == playerIn) {
                this.openGUI(playerIn, 0);
            }
            else if (ownerPlayer != null) {
                this.openGUI(playerIn, 1);
            }
        }
        return true;
    }
    
    @Override
    public DynamicContainer getDynamicContainer(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        if (ID == 0) {
            return new DynamicPlayerChestConfig(player);
        }
        if (ID == 1) {
            if (world.field_72995_K) {
                return new DynamicPlayerChest(player, (IItemHandler)new ItemStackHandler(40));
            }
            return new DynamicPlayerChest(player, (IItemHandler)this.PLAYER_HANDLER);
        }
        else {
            if (ID != 2) {
                return null;
            }
            if (world.field_72995_K) {
                return new DynamicPlayerChest(player, (IItemHandler)new ItemStackHandler(40));
            }
            final List<EntityMinecartChest> ents = world.func_72872_a((Class)EntityMinecartChest.class, new AxisAlignedBB((double)x, (double)y, (double)z, (double)(x + 1), (double)(y + 1), (double)(z + 1)).func_72314_b(10.0, 10.0, 10.0));
            if (ents == null || ents.isEmpty()) {
                return new DynamicPlayerChest(player, (IItemHandler)EmptyHandlerModifiable.INSTANCE);
            }
            final EntityMinecartChest entityMinecartChest = ents.get(0);
            final InvWrapper invWrapper = new InvWrapper((IInventory)entityMinecartChest);
            return new DynamicPlayerChest(player, (IItemHandler)new IItemHandlerModifiableCompat() {
                @Override
                public void setStackInSlot(final int slot, @ItemStackNonNull final ItemStack stack) {
                    if (slot < invWrapper.getSlots()) {
                        invWrapper.setStackInSlot(slot, stack);
                    }
                }
                
                public int getSlots() {
                    return 40;
                }
                
                @ItemStackNonNull
                public ItemStack getStackInSlot(final int slot) {
                    if (slot < invWrapper.getSlots()) {
                        return invWrapper.getStackInSlot(slot);
                    }
                    return StackHelper.empty();
                }
                
                @ItemStackNonNull
                public ItemStack insertItem(final int slot, @ItemStackNonNull final ItemStack stack, final boolean simulate) {
                    if (slot < invWrapper.getSlots()) {
                        return invWrapper.insertItem(slot, stack, simulate);
                    }
                    return stack;
                }
                
                @ItemStackNonNull
                public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
                    if (slot < invWrapper.getSlots()) {
                        return invWrapper.extractItem(slot, amount, simulate);
                    }
                    return StackHelper.empty();
                }
            });
        }
    }
    
    @Override
    public void breakBlock(final World worldIn, final BlockPos pos, final IBlockState state) {
    }
    
    static {
        col = new int[] { -2142220208, -2130751408, -2142175408, -2130706433 };
    }
    
    public class DynamicPlayerChest extends DynamicContainerTile
    {
        IItemHandler target;
        
        public DynamicPlayerChest(final EntityPlayer player, final IItemHandler target) {
            super(TilePlayerChest.this);
            this.target = target;
            final int x = 4;
            int y = 4;
            this.addWidget(new WidgetTextData(x, y, 162) {
                @Override
                public void addToDescription(final XUPacketBuffer packet) {
                    packet.writeString((TilePlayerChest.this.profile == null) ? "" : TilePlayerChest.this.profile.getName());
                }
                
                @Override
                protected String constructText(final XUPacketBuffer packet) {
                    final String s = packet.readString();
                    if (StringUtils.func_151246_b(s)) {
                        return "";
                    }
                    return Lang.translateArgs("%s's Inventory", s);
                }
            });
            y += 9;
            for (int i = 0; i < 4; ++i) {
                final int finalI = i;
                this.addWidget(new WidgetSlotAccess(target, 36 + finalI, x + finalI * 18, y) {
                    @SideOnly(Side.CLIENT)
                    public String func_178171_c() {
                        return ItemArmor.field_94603_a[3 - finalI];
                    }
                    
                    public int func_75219_a() {
                        return 1;
                    }
                    
                    @Override
                    public boolean func_75214_a(final ItemStack stack) {
                        if (!super.func_75214_a(stack)) {
                            return false;
                        }
                        final EntityPlayerMP ownerPlayer = TilePlayerChest.this.getOwnerPlayer();
                        return ownerPlayer != null && stack.func_77973_b().isValidArmor(stack, EntityEquipmentSlot.values()[2 + finalI], (Entity)ownerPlayer);
                    }
                });
            }
            y += 18;
            for (int j = 0; j < 3; ++j) {
                for (int k = 0; k < 9; ++k) {
                    this.addWidget(new WidgetSlotAccess(target, k + j * 9 + 9, x + k * 18, y + 14 + j * 18));
                }
            }
            for (int j = 0; j < 9; ++j) {
                this.addWidget(new WidgetSlotAccess(target, j, x + j * 18, y + 14 + 58));
            }
            this.cropAndAddPlayerSlots(player.field_71071_by);
            this.validate();
        }
        
        @Override
        public boolean func_75145_c(@Nonnull final EntityPlayer playerIn) {
            return super.func_75145_c(playerIn);
        }
        
        public class WidgetSlotAccess extends WidgetSlotItemHandler implements IWidgetServerNetwork
        {
            byte accessType;
            
            public WidgetSlotAccess(final IItemHandler itemHandler, final int index, final int xPosition, final int yPosition) {
                super(itemHandler, index, xPosition, yPosition);
                this.accessType = 3;
            }
            
            @Override
            public void addToDescription(final XUPacketBuffer packet) {
                packet.writeByte(this.accessType = (byte)((TilePlayerChest.this.insertable.contains(this.index) ? 1 : 0) | (TilePlayerChest.this.extractable.contains(this.index) ? 2 : 0)));
            }
            
            @Override
            public void handleDescriptionPacket(final XUPacketBuffer packet) {
                this.accessType = packet.readByte();
            }
            
            public boolean func_75214_a(final ItemStack stack) {
                return (this.accessType & 0x1) != 0x0 && super.func_75214_a(stack);
            }
            
            public boolean func_82869_a(final EntityPlayer playerIn) {
                return (this.accessType & 0x2) != 0x0 && super.func_82869_a(playerIn);
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                gui.func_73729_b(guiLeft + this.getX(), guiTop + this.getY(), 0, 0, 18, 18);
                final int color = TilePlayerChest.col[this.accessType & 0x3];
                GlStateManager.func_179131_c(ColorHelper.getRF(color), ColorHelper.getGF(color), ColorHelper.getBF(color), 1.0f);
                gui.func_73729_b(guiLeft + this.getX() + 1, guiTop + this.getY() + 1, 1, 1, 16, 16);
            }
        }
    }
    
    public class DynamicPlayerChestConfig extends DynamicContainerTile
    {
        int clickType;
        
        public DynamicPlayerChestConfig(final EntityPlayer player) {
            super(TilePlayerChest.this);
            this.clickType = -1;
            final int x = 4;
            int y = 4;
            this.addWidget(new WidgetTextData(x, y, 162) {
                @Override
                public void addToDescription(final XUPacketBuffer packet) {
                    packet.writeString((TilePlayerChest.this.profile == null) ? "" : TilePlayerChest.this.profile.getName());
                }
                
                @SideOnly(Side.CLIENT)
                @Override
                protected String constructText(final XUPacketBuffer packet) {
                    final String s = packet.readString();
                    if (StringUtils.func_151246_b(s)) {
                        return "";
                    }
                    return Lang.translateArgs("%s's Inventory", s);
                }
            });
            y += 9;
            this.addWidget(new WidgetText(x, y, Lang.translate("Configuration")));
            y += 9;
            for (int i = 0; i < 4; ++i) {
                final int finalI = i;
                this.addWidget(new WidgetClickableSlot(36 + finalI, x + finalI * 18, y) {
                    @SideOnly(Side.CLIENT)
                    @Override
                    public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
                        super.renderBackground(manager, gui, guiLeft, guiTop);
                        if (StackHelper.isNonNull(this.displayStack)) {
                            return;
                        }
                        final TextureAtlasSprite textureExtry = Minecraft.func_71410_x().func_147117_R().getTextureExtry(ItemArmor.field_94603_a[3 - finalI]);
                        if (textureExtry != null) {
                            manager.func_110577_a(TextureMap.field_110575_b);
                            gui.func_175175_a(guiLeft + this.getX() + 1, guiTop + this.getY() + 1, textureExtry, 16, 16);
                            manager.func_110577_a(gui.getWidgetTexture());
                        }
                    }
                });
            }
            y += 18;
            for (int j = 0; j < 3; ++j) {
                for (int k = 0; k < 9; ++k) {
                    this.addWidget(new WidgetClickableSlot(k + j * 9 + 9, x + k * 18, y + 14 + j * 18));
                }
            }
            for (int j = 0; j < 9; ++j) {
                this.addWidget(new WidgetClickableSlot(j, x + j * 18, y + 14 + 58));
            }
            this.cropAndAddPlayerSlots(player.field_71071_by);
            this.validate();
        }
        
        @ItemStackNonNull
        @Override
        public ItemStack func_82846_b(final EntityPlayer par1EntityPlayer, final int par2) {
            return super.func_82846_b(par1EntityPlayer, par2);
        }
        
        @Override
        public boolean func_75145_c(@Nonnull final EntityPlayer playerIn) {
            return (this.isClient || playerIn == TilePlayerChest.this.getOwnerPlayer()) && super.func_75145_c(playerIn) && TilePlayerChest.this.active;
        }
        
        public class WidgetClickableSlot extends WidgetClick implements IWidgetServerNetwork
        {
            private final int slot;
            ItemStack displayStack;
            byte accessType;
            boolean overMe;
            
            public WidgetClickableSlot(final int slot, final int x, final int y) {
                super(x, y, 18, 18);
                this.accessType = 0;
                this.overMe = false;
                this.slot = slot;
            }
            
            @Override
            public void onClick(final byte b) {
                if ((b & 0x1) != 0x0) {
                    TilePlayerChest.this.insertable.add(this.slot);
                }
                else {
                    TilePlayerChest.this.insertable.remove(this.slot);
                }
                if ((b & 0x2) != 0x0) {
                    TilePlayerChest.this.extractable.add(this.slot);
                }
                else {
                    TilePlayerChest.this.extractable.remove(this.slot);
                }
            }
            
            @Override
            public void addToDescription(final XUPacketBuffer packet) {
                packet.writeByte((TilePlayerChest.this.insertable.contains(this.slot) ? 1 : 0) | (TilePlayerChest.this.extractable.contains(this.slot) ? 2 : 0));
                packet.writeItemStack(TilePlayerChest.this.PLAYER_HANDLER.getStackInSlot(this.slot));
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public void handleDescriptionPacket(final XUPacketBuffer packet) {
                this.accessType = packet.readByte();
                this.displayStack = packet.readItemStack();
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public void renderForeground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
                if (StackHelper.isNull(this.displayStack)) {
                    return;
                }
                GlStateManager.func_179145_e();
                RenderHelper.func_74520_c();
                gui.renderStack(this.displayStack, guiLeft + this.getX() + 1, guiTop + this.getY() + 1, null);
                RenderHelper.func_74518_a();
                GlStateManager.func_179140_f();
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                gui.func_73729_b(guiLeft + this.getX(), guiTop + this.getY(), 0, 0, 18, 18);
                final int color = TilePlayerChest.col[this.accessType & 0x3];
                GlStateManager.func_179131_c(ColorHelper.getRF(color), ColorHelper.getGF(color), ColorHelper.getBF(color), 1.0f);
                gui.func_73729_b(guiLeft + this.getX() + 1, guiTop + this.getY() + 1, 1, 1, 16, 16);
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public void mouseClicked(final int mouseX, final int mouseY, final int mouseButton, final boolean mouseOver) {
                if (mouseOver && (mouseButton == 0 || mouseButton == 1)) {
                    DynamicPlayerChestConfig.this.clickType = (this.accessType + (mouseButton * 2 - 1) & 0x3);
                    this.overMe = true;
                    this.sendClick(DynamicPlayerChestConfig.this.clickType);
                }
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public void mouseReleased(final int mouseX, final int mouseY, final int mouseButton, final boolean mouseOver) {
                super.mouseReleased(mouseX, mouseY, mouseButton, mouseOver);
                DynamicPlayerChestConfig.this.clickType = -1;
                this.overMe = false;
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public void mouseClickMove(final int mouseX, final int mouseY, final int mouseButton, final long timeSinceLastMove, final boolean mouseOver) {
                if (mouseOver && DynamicPlayerChestConfig.this.clickType != -1 && !this.overMe) {
                    this.sendClick(DynamicPlayerChestConfig.this.clickType);
                    this.overMe = true;
                }
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public List<String> getToolTip() {
                final ArrayList<String> strings = Lists.newArrayList();
                switch (this.accessType) {
                    case 0: {
                        strings.add(ChatFormatting.GRAY + Lang.translate("No Access") + ChatFormatting.RESET);
                        break;
                    }
                    case 1: {
                        strings.add(ChatFormatting.RED + Lang.translate("Insert Only") + ChatFormatting.RESET);
                        break;
                    }
                    case 2: {
                        strings.add(ChatFormatting.GREEN + Lang.translate("Extract Only") + ChatFormatting.RESET);
                        break;
                    }
                    case 3: {
                        strings.add(ChatFormatting.WHITE + Lang.translate("Full Access") + ChatFormatting.RESET);
                        break;
                    }
                }
                return strings;
            }
        }
    }
}
