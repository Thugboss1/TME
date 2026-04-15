// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.items;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.inventory.ContainerMerchant;
import net.minecraft.inventory.ContainerWorkbench;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.rwtema.extrautils2.compatibility.CompatHelper112;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.utils.Lang;
import com.mojang.realmsclient.gui.ChatFormatting;
import net.minecraft.nbt.NBTTagCompound;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.item.EnumRarity;
import com.rwtema.extrautils2.utils.datastructures.ThreadLocalBoolean;
import com.google.common.collect.ImmutableList;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.client.Minecraft;
import com.google.common.cache.CacheLoader;
import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import java.util.Iterator;
import java.util.ArrayList;
import com.rwtema.extrautils2.utils.helpers.QuadHelper;
import com.google.common.collect.Lists;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import com.rwtema.extrautils2.backend.IXUItem;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import com.google.common.cache.LoadingCache;
import com.rwtema.extrautils2.backend.ModifyingBakedModel;
import com.rwtema.extrautils2.backend.model.PassthruModelItem;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.rwtema.extrautils2.backend.model.Textures;
import net.minecraft.init.Blocks;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import net.minecraft.init.Enchantments;
import net.minecraft.init.Items;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.item.ItemStack;
import java.util.WeakHashMap;
import com.rwtema.extrautils2.backend.XUItem;

public class ItemFakeCopy extends XUItem
{
    static WeakHashMap<ItemStack, Long> lastTooltipTime;
    
    public ItemFakeCopy() {
        MinecraftForge.EVENT_BUS.register((Object)this);
        this.func_77627_a(true);
    }
    
    public static boolean showAllItems() {
        return false;
    }
    
    public static ItemStack getOriginalStack(final int itemDamage) {
        switch (itemDamage) {
            case 8: {
                return new ItemStack(Items.field_151156_bN);
            }
            case 1: {
                return new ItemStack(Items.field_151045_i);
            }
            case 2: {
                final ItemStack itemStack = new ItemStack(Items.field_151046_w);
                itemStack.func_77966_a(Enchantments.field_185308_t, 6);
                itemStack.func_77966_a(Enchantments.field_185305_q, 10);
                return itemStack;
            }
            case 3: {
                return XU2Entries.lawSword.newStack();
            }
            case 4: {
                return new ItemStack(Blocks.field_150340_R);
            }
            case 5: {
                return new ItemStack(Blocks.field_150380_bt);
            }
            case 6: {
                return new ItemStack(Blocks.field_150475_bE);
            }
            case 7: {
                return new ItemStack(Blocks.field_150484_ah);
            }
            default: {
                return new ItemStack(Items.field_151055_y);
            }
        }
    }
    
    @Override
    public void registerTextures() {
        Textures.register("cardboard");
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public TextureAtlasSprite getBaseTexture() {
        return Textures.MISSING_SPRITE;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public IBakedModel createModel(final int metadata) {
        return (IBakedModel)new PassthruModelItem() {
            private ModifyingBakedModel.IQuadReDesigner carboardifier = new ModifyingBakedModel.IQuadReDesigner() {
                @Nonnull
                @Override
                public List<BakedQuad> redesign(@Nonnull final List<BakedQuad> original, final IBakedModel base, final IBlockState state, final EnumFacing side, final long rand) {
                    final ArrayList<BakedQuad> list = Lists.newArrayListWithExpectedSize(original.size());
                    final TextureAtlasSprite sprite = Textures.getSprite("cardboard");
                    for (final BakedQuad quad : original) {
                        list.addAll(QuadHelper.trySplitQuad(quad, sprite));
                    }
                    return list;
                }
            };
            private LoadingCache<ItemStack, ModifyingBakedModel> cache = CacheBuilder.newBuilder().expireAfterWrite(4L, TimeUnit.SECONDS).build((CacheLoader)new CacheLoader<ItemStack, ModifyingBakedModel>() {
                public ModifyingBakedModel load(@Nonnull final ItemStack key) throws Exception {
                    final ItemStack duplicate = ItemFakeCopy.this.getDuplicate(key);
                    final IBakedModel duplicateModel = Minecraft.func_71410_x().func_175599_af().func_175037_a().func_178089_a(duplicate);
                    final IBakedModel finalModel = duplicateModel.func_188617_f().handleItemState(duplicateModel, duplicate, (World)null, (EntityLivingBase)null);
                    return ModifyingBakedModel.create(finalModel, PassthruModelItem.this.carboardifier);
                }
            });
            ItemOverrideList list = new ItemOverrideList((List)ImmutableList.of()) {
                ThreadLocalBoolean avoidRecursion = new ThreadLocalBoolean(false);
                
                @Nonnull
                public IBakedModel handleItemState(@Nonnull final IBakedModel originalModel, final ItemStack stack, @Nonnull final World world, @Nonnull final EntityLivingBase entity) {
                    if (stack.func_77952_i() == 0 && (!stack.func_77942_o() || !stack.func_77978_p().func_74764_b("Item"))) {
                        return PassthruModelItem.this.overrideList.handleItemState(originalModel, stack, world, entity);
                    }
                    if (this.avoidRecursion.get()) {
                        return originalModel;
                    }
                    this.avoidRecursion.set(true);
                    final ItemStack duplicate = ItemFakeCopy.this.getDuplicate(stack);
                    final IBakedModel duplicateModel = Minecraft.func_71410_x().func_175599_af().func_175037_a().func_178089_a(duplicate);
                    final IBakedModel finalModel = duplicateModel.func_188617_f().handleItemState(duplicateModel, duplicate, (World)null, (EntityLivingBase)null);
                    this.avoidRecursion.set(false);
                    if (ItemFakeCopy.this.isInsideInventory(stack) && ItemFakeCopy.this.hasTooltippedRecently(stack)) {
                        return (IBakedModel)PassthruModelItem.this.cache.getUnchecked((Object)stack);
                    }
                    return finalModel;
                }
            };
            
            @Nonnull
            @Override
            public ItemOverrideList func_188617_f() {
                return this.list;
            }
        };
    }
    
    public boolean hasTooltippedRecently(final ItemStack stack) {
        final Long aLong = ItemFakeCopy.lastTooltipTime.get(stack);
        if (aLong != null) {
            final long l = System.currentTimeMillis() - aLong;
            return l <= 1000L;
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addQuads(final PassthruModelItem.ModelLayer model, final ItemStack stack, final World world, final EntityLivingBase entity) {
        model.addTintedSprite(Textures.getSprite("cardboard"), true, 0);
    }
    
    @Override
    public int getMaxMetadata() {
        return 0;
    }
    
    public boolean func_77636_d(final ItemStack stack) {
        return this.getDuplicate(stack).func_77962_s();
    }
    
    @Nonnull
    public EnumRarity func_77613_e(final ItemStack stack) {
        return this.getDuplicate(stack).func_77953_t();
    }
    
    public ItemStack getDuplicate(final ItemStack stack) {
        if (stack.func_77942_o()) {
            final NBTTagCompound tag = stack.func_77978_p();
            if (tag.func_150297_b("Item", 10)) {
                final ItemStack item = StackHelper.loadFromNBT(tag.func_74775_l("Item"));
                if (StackHelper.isNonNull(item)) {
                    return item;
                }
            }
        }
        final int itemDamage = stack.func_77952_i();
        return getOriginalStack(itemDamage);
    }
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    @Override
    public String func_77653_i(@Nonnull final ItemStack stack) {
        final String displayName = this.getDuplicate(stack).func_82833_r();
        if (this.isInsideInventory(stack) && this.hasTooltippedRecently(stack)) {
            return Lang.translateArgs("%s (Fake)", ChatFormatting.STRIKETHROUGH + displayName + ChatFormatting.RESET);
        }
        return displayName;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addInformation(final ItemStack stack, final EntityPlayer playerIn, final List<String> tooltip, final boolean advanced) {
        super.addInformation(stack, playerIn, tooltip, advanced);
        final ItemStack duplicate = this.getDuplicate(stack);
        tooltip.add(Lang.translateArgs("On close inspection, this %s", duplicate.func_82833_r()));
        if (duplicate.func_77962_s()) {
            tooltip.add(Lang.translate("is a fake made out of enchanted cardboard."));
        }
        else {
            tooltip.add(Lang.translate("is a fake made out of cardboard."));
        }
        tooltip.add(Lang.translate("Hope you got a receipt."));
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void changeToolTip(final ItemTooltipEvent event) {
        final ItemStack itemStack = event.getItemStack();
        if (StackHelper.isNull(itemStack) || itemStack.func_77973_b() != this) {
            return;
        }
        if (this.isInsideInventory(itemStack)) {
            ItemFakeCopy.lastTooltipTime.put(itemStack, System.currentTimeMillis());
            return;
        }
        final ItemStack duplicate = this.getDuplicate(itemStack);
        final List<String> toolTip = event.getToolTip();
        toolTip.clear();
        toolTip.addAll(CompatHelper112.getTooltip(duplicate, event));
    }
    
    @SideOnly(Side.CLIENT)
    private boolean isInsideInventory(final ItemStack itemStack) {
        final EntityPlayerSP thePlayer = Minecraft.func_71410_x().field_71439_g;
        if (thePlayer == null) {
            return false;
        }
        if (thePlayer.field_71070_bA instanceof ContainerWorkbench) {
            return true;
        }
        if (thePlayer.field_71070_bA instanceof ContainerMerchant) {
            return false;
        }
        final InventoryPlayer inv = thePlayer.field_71071_by;
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            if (inv.func_70301_a(i) == itemStack) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void getSubItemsBase(@Nonnull final Item itemIn, final CreativeTabs tab, final List<ItemStack> subItems) {
        if (showAllItems()) {}
    }
    
    static {
        ItemFakeCopy.lastTooltipTime = new WeakHashMap<ItemStack, Long>();
    }
}
