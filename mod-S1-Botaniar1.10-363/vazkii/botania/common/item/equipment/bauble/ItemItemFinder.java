// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.bauble;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import vazkii.botania.client.core.helper.IconHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.inventory.EntityEquipmentSlot;
import vazkii.botania.client.core.handler.MiscellaneousIcons;
import baubles.api.BaubleType;
import net.minecraft.tileentity.TileEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.nbt.NBTBase;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.entity.passive.EntityVillager;
import baubles.api.BaublesApi;
import net.minecraftforge.items.wrapper.InvWrapper;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.item.EntityItem;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.util.math.AxisAlignedBB;
import vazkii.botania.api.BotaniaAPI;
import java.util.Arrays;
import gnu.trove.list.array.TIntArrayList;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.nbt.NBTTagLong;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import vazkii.botania.common.Botania;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.item.IBaubleRender;

public class ItemItemFinder extends ItemBauble implements IBaubleRender
{
    private static final String TAG_ENTITY_POSITIONS = "highlightPositionsEnt";
    private static final String TAG_BLOCK_POSITIONS = "highlightPositionsBlock1";
    
    public ItemItemFinder() {
        super("itemFinder");
    }
    
    @Override
    public void onWornTick(final ItemStack stack, final EntityLivingBase player) {
        super.onWornTick(stack, player);
        if (!(player instanceof EntityPlayer)) {
            return;
        }
        if (player.field_70170_p.field_72995_K) {
            this.tickClient(stack, (EntityPlayer)player);
        }
        else {
            this.tickServer(stack, (EntityPlayer)player);
        }
    }
    
    protected void tickClient(final ItemStack stack, final EntityPlayer player) {
        if (!Botania.proxy.isTheClientPlayer((EntityLivingBase)player)) {
            return;
        }
        final NBTTagList blocks = ItemNBTHelper.getList(stack, "highlightPositionsBlock1", 4, false);
        Botania.proxy.setWispFXDepthTest(false);
        for (int i = 0; i < blocks.func_74745_c(); ++i) {
            final BlockPos pos = BlockPos.func_177969_a(((NBTTagLong)blocks.func_179238_g(i)).func_150291_c());
            final float m = 0.02f;
            Botania.proxy.wispFX(pos.func_177958_n() + (float)Math.random(), pos.func_177956_o() + (float)Math.random(), pos.func_177952_p() + (float)Math.random(), (float)Math.random(), (float)Math.random(), (float)Math.random(), 0.15f + 0.05f * (float)Math.random(), m * (float)(Math.random() - 0.5), m * (float)(Math.random() - 0.5), m * (float)(Math.random() - 0.5));
        }
        final int[] intArray;
        final int[] entities = intArray = ItemNBTHelper.getIntArray(stack, "highlightPositionsEnt");
        for (final int j : intArray) {
            final Entity e = player.field_70170_p.func_73045_a(j);
            if (e != null && Math.random() < 0.6) {
                Botania.proxy.setWispFXDepthTest(Math.random() < 0.6);
                Botania.proxy.wispFX(e.field_70165_t + (float)(Math.random() * 0.5 - 0.25) * 0.45f, e.field_70163_u + e.field_70131_O, e.field_70161_v + (float)(Math.random() * 0.5 - 0.25) * 0.45f, (float)Math.random(), (float)Math.random(), (float)Math.random(), 0.15f + 0.05f * (float)Math.random(), -0.05f - 0.03f * (float)Math.random());
            }
        }
        Botania.proxy.setWispFXDepthTest(true);
    }
    
    protected void tickServer(final ItemStack stack, final EntityPlayer player) {
        final TIntArrayList entPosBuilder = new TIntArrayList();
        final NBTTagList blockPosBuilder = new NBTTagList();
        this.scanForStack(player.func_184614_ca(), player, entPosBuilder, blockPosBuilder);
        this.scanForStack(player.func_184592_cb(), player, entPosBuilder, blockPosBuilder);
        final int[] currentEnts = entPosBuilder.toArray();
        final boolean entsEqual = Arrays.equals(currentEnts, ItemNBTHelper.getIntArray(stack, "highlightPositionsEnt"));
        final boolean blocksEqual = blockPosBuilder.equals((Object)ItemNBTHelper.getList(stack, "highlightPositionsBlock1", 4, false));
        if (!entsEqual) {
            ItemNBTHelper.setIntArray(stack, "highlightPositionsEnt", currentEnts);
        }
        if (!blocksEqual) {
            ItemNBTHelper.setList(stack, "highlightPositionsBlock1", blockPosBuilder);
        }
        if (!entsEqual || !blocksEqual) {
            BotaniaAPI.internalHandler.sendBaubleUpdatePacket(player, 4);
        }
    }
    
    private void scanForStack(final ItemStack pstack, final EntityPlayer player, final TIntArrayList entIdBuilder, final NBTTagList blockPosBuilder) {
        if (!pstack.func_190926_b() || player.func_70093_af()) {
            int range = 24;
            final List<Entity> entities = player.field_70170_p.func_72872_a((Class)Entity.class, new AxisAlignedBB(player.field_70165_t - range, player.field_70163_u - range, player.field_70161_v - range, player.field_70165_t + range, player.field_70163_u + range, player.field_70161_v + range));
            for (final Entity e : entities) {
                if (e == player) {
                    continue;
                }
                if (e.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null) && !(e instanceof EntityPlayer)) {
                    if (!this.scanInventory((IItemHandler)e.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null), pstack)) {
                        continue;
                    }
                    entIdBuilder.add(e.func_145782_y());
                }
                else if (e instanceof EntityItem) {
                    final EntityItem item = (EntityItem)e;
                    final ItemStack istack = item.func_92059_d();
                    if (!player.func_70093_af() && (!istack.func_77969_a(pstack) || !ItemStack.func_77970_a(istack, pstack))) {
                        continue;
                    }
                    entIdBuilder.add(item.func_145782_y());
                }
                else if (e instanceof IInventory) {
                    final IInventory inv = (IInventory)e;
                    if (!this.scanInventory((IItemHandler)new InvWrapper(inv), pstack)) {
                        continue;
                    }
                    entIdBuilder.add(e.func_145782_y());
                }
                else if (e instanceof EntityPlayer) {
                    final EntityPlayer player_ = (EntityPlayer)e;
                    final IItemHandler playerInv = (IItemHandler)player.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
                    final IItemHandler binv = (IItemHandler)BaublesApi.getBaublesHandler(player);
                    if (!this.scanInventory(binv, pstack) && !this.scanInventory(playerInv, pstack)) {
                        continue;
                    }
                    entIdBuilder.add(player_.func_145782_y());
                }
                else {
                    if (!(e instanceof EntityVillager)) {
                        continue;
                    }
                    final EntityVillager villager = (EntityVillager)e;
                    final ArrayList<MerchantRecipe> recipes = (ArrayList<MerchantRecipe>)villager.func_70934_b(player);
                    if (pstack.func_190926_b() || recipes == null) {
                        continue;
                    }
                    for (final MerchantRecipe recipe : recipes) {
                        if (recipe != null && !recipe.func_82784_g() && (this.equalStacks(pstack, recipe.func_77394_a()) || this.equalStacks(pstack, recipe.func_77397_d()))) {
                            entIdBuilder.add(villager.func_145782_y());
                            break;
                        }
                    }
                }
            }
            if (!pstack.func_190926_b()) {
                range = 12;
                final BlockPos pos = new BlockPos((Entity)player);
                for (final BlockPos pos_ : BlockPos.func_177975_b(pos.func_177982_a(-range, -range, -range), pos.func_177982_a(range + 1, range + 1, range + 1))) {
                    final TileEntity tile = player.field_70170_p.func_175625_s(pos_);
                    if (tile != null) {
                        boolean foundCap = false;
                        for (final EnumFacing e2 : EnumFacing.field_82609_l) {
                            if (tile.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, e2) && this.scanInventory((IItemHandler)tile.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, e2), pstack)) {
                                blockPosBuilder.func_74742_a((NBTBase)new NBTTagLong(pos_.func_177986_g()));
                                foundCap = true;
                                break;
                            }
                        }
                        if (foundCap || !(tile instanceof IInventory)) {
                            continue;
                        }
                        final IInventory inv2 = (IInventory)tile;
                        if (!this.scanInventory((IItemHandler)new InvWrapper(inv2), pstack)) {
                            continue;
                        }
                        blockPosBuilder.func_74742_a((NBTBase)new NBTTagLong(pos_.func_177986_g()));
                    }
                }
            }
        }
    }
    
    private boolean equalStacks(final ItemStack stack1, final ItemStack stack2) {
        return stack1.func_77969_a(stack2) && ItemStack.func_77970_a(stack1, stack2);
    }
    
    private boolean scanInventory(final IItemHandler inv, final ItemStack pstack) {
        if (pstack.func_190926_b() || inv == null) {
            return false;
        }
        for (int l = 0; l < inv.getSlots(); ++l) {
            final ItemStack istack = inv.getStackInSlot(l);
            if (!istack.func_190926_b() && this.equalStacks(istack, pstack)) {
                return true;
            }
        }
        return false;
    }
    
    public BaubleType getBaubleType(final ItemStack arg0) {
        return BaubleType.HEAD;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onPlayerBaubleRender(final ItemStack stack, final EntityPlayer player, final RenderType type, final float partialTicks) {
        final TextureAtlasSprite gemIcon = MiscellaneousIcons.INSTANCE.itemFinderGem;
        if (type == RenderType.HEAD) {
            final float f = gemIcon.func_94209_e();
            final float f2 = gemIcon.func_94212_f();
            final float f3 = gemIcon.func_94206_g();
            final float f4 = gemIcon.func_94210_h();
            final boolean armor = !player.func_184582_a(EntityEquipmentSlot.HEAD).func_190926_b();
            Helper.translateToHeadLevel(player);
            Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
            GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179109_b(-0.4f, -1.4f, armor ? -0.3f : -0.25f);
            GlStateManager.func_179152_a(0.75f, 0.75f, 0.75f);
            IconHelper.renderIconIn3D(Tessellator.func_178181_a(), f2, f3, f, f4, gemIcon.func_94211_a(), gemIcon.func_94216_b(), 0.0625f);
        }
    }
}
