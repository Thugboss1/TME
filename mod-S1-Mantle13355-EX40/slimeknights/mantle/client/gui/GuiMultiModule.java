// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.gui;

import java.io.IOException;
import slimeknights.mantle.inventory.SlotWrapper;
import net.minecraft.inventory.Slot;
import javax.annotation.Nonnull;
import slimeknights.mantle.Mantle;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.GlStateManager;
import java.util.Iterator;
import java.util.ArrayList;
import java.awt.Rectangle;
import com.google.common.collect.Lists;
import net.minecraft.inventory.Container;
import slimeknights.mantle.inventory.ContainerMultiModule;
import java.util.List;
import java.lang.reflect.Field;
import net.minecraftforge.fml.common.Optional;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.inventory.GuiContainer;

@SideOnly(Side.CLIENT)
@Optional.Interface(iface = "codechicken.nei.api.INEIGuiHandler", modid = "NotEnoughItems")
public class GuiMultiModule extends GuiContainer
{
    private static Field NEI_Manager;
    protected List<GuiModule> modules;
    public int cornerX;
    public int cornerY;
    public int realWidth;
    public int realHeight;
    
    public GuiMultiModule(final ContainerMultiModule container) {
        super((Container)container);
        this.modules = Lists.newArrayList();
        this.realWidth = -1;
        this.realHeight = -1;
    }
    
    protected void addModule(final GuiModule module) {
        this.modules.add(module);
    }
    
    public List<Rectangle> getModuleAreas() {
        final List<Rectangle> areas = new ArrayList<Rectangle>(this.modules.size());
        for (final GuiModule module : this.modules) {
            areas.add(module.getArea());
        }
        return areas;
    }
    
    public void func_73866_w_() {
        if (this.realWidth > -1) {
            this.field_146999_f = this.realWidth;
            this.field_147000_g = this.realHeight;
        }
        super.func_73866_w_();
        this.cornerX = this.field_147003_i;
        this.cornerY = this.field_147009_r;
        this.realWidth = this.field_146999_f;
        this.realHeight = this.field_147000_g;
        for (final GuiModule module : this.modules) {
            this.updateSubmodule(module);
        }
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        for (final GuiModule module : this.modules) {
            module.handleDrawGuiContainerBackgroundLayer(partialTicks, mouseX, mouseY);
        }
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.drawContainerName();
        this.drawPlayerInventoryName();
        for (final GuiModule module : this.modules) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)(-this.field_147003_i), (float)(-this.field_147009_r), 0.0f);
            GlStateManager.func_179109_b((float)module.field_147003_i, (float)module.field_147009_r, 0.0f);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            module.handleDrawGuiContainerForegroundLayer(mouseX, mouseY);
            GlStateManager.func_179121_F();
        }
    }
    
    protected void drawBackground(final ResourceLocation background) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(background);
        this.func_73729_b(this.cornerX, this.cornerY, 0, 0, this.realWidth, this.realHeight);
    }
    
    protected void drawContainerName() {
        final ContainerMultiModule multiContainer = (ContainerMultiModule)this.field_147002_h;
        final String localizedName = multiContainer.getInventoryDisplayName();
        if (localizedName != null) {
            this.field_146289_q.func_78276_b(localizedName, 8, 6, 4210752);
        }
    }
    
    protected void drawPlayerInventoryName() {
        final String localizedName = Minecraft.func_71410_x().field_71439_g.field_71071_by.func_145748_c_().func_150260_c();
        this.field_146289_q.func_78276_b(localizedName, 8, this.field_147000_g - 96 + 2, 4210752);
    }
    
    public void func_146280_a(final Minecraft mc, final int width, final int height) {
        super.func_146280_a(mc, width, height);
        try {
            for (final GuiModule module : this.modules) {
                module.func_146280_a(mc, width, height);
                if (GuiMultiModule.NEI_Manager != null) {
                    GuiMultiModule.NEI_Manager.set(module, GuiMultiModule.NEI_Manager.get(this));
                }
                this.updateSubmodule(module);
            }
        }
        catch (final IllegalAccessException e) {
            Mantle.logger.error((Object)e);
        }
    }
    
    public void func_175273_b(@Nonnull final Minecraft mc, final int width, final int height) {
        super.func_175273_b(mc, width, height);
        for (final GuiModule module : this.modules) {
            module.func_175273_b(mc, width, height);
            this.updateSubmodule(module);
        }
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        final int oldX = this.field_147003_i;
        final int oldY = this.field_147009_r;
        final int oldW = this.field_146999_f;
        final int oldH = this.field_147000_g;
        this.field_147003_i = this.cornerX;
        this.field_147009_r = this.cornerY;
        this.field_146999_f = this.realWidth;
        this.field_147000_g = this.realHeight;
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
        this.field_147003_i = oldX;
        this.field_147009_r = oldY;
        this.field_146999_f = oldW;
        this.field_147000_g = oldH;
    }
    
    protected boolean func_146978_c(final int left, final int top, final int right, final int bottom, int pointX, int pointY) {
        pointX -= this.cornerX;
        pointY -= this.cornerY;
        return pointX >= left - 1 && pointX < left + right + 1 && pointY >= top - 1 && pointY < top + bottom + 1;
    }
    
    protected void updateSubmodule(final GuiModule module) {
        module.updatePosition(this.cornerX, this.cornerY, this.realWidth, this.realHeight);
        if (module.field_147003_i < this.field_147003_i) {
            this.field_146999_f += this.field_147003_i - module.field_147003_i;
            this.field_147003_i = module.field_147003_i;
        }
        if (module.field_147009_r < this.field_147009_r) {
            this.field_147000_g += this.field_147009_r - module.field_147009_r;
            this.field_147009_r = module.field_147009_r;
        }
        if (module.guiRight() > this.field_147003_i + this.field_146999_f) {
            this.field_146999_f = module.guiRight() - this.field_147003_i;
        }
        if (module.guiBottom() > this.field_147009_r + this.field_147000_g) {
            this.field_147000_g = module.guiBottom() - this.field_147009_r;
        }
    }
    
    public void func_146977_a(final Slot slotIn) {
        final GuiModule module = this.getModuleForSlot(slotIn.field_75222_d);
        if (module != null) {
            Slot slot = slotIn;
            if (slotIn instanceof SlotWrapper) {
                slot = ((SlotWrapper)slotIn).parent;
            }
            if (!module.shouldDrawSlot(slot)) {
                return;
            }
        }
        if (slotIn instanceof SlotWrapper) {
            slotIn.field_75223_e = ((SlotWrapper)slotIn).parent.field_75223_e;
            slotIn.field_75221_f = ((SlotWrapper)slotIn).parent.field_75221_f;
        }
        super.func_146977_a(slotIn);
    }
    
    public boolean func_146981_a(final Slot slotIn, final int mouseX, final int mouseY) {
        final GuiModule module = this.getModuleForSlot(slotIn.field_75222_d);
        if (module != null) {
            Slot slot = slotIn;
            if (slotIn instanceof SlotWrapper) {
                slot = ((SlotWrapper)slotIn).parent;
            }
            if (!module.shouldDrawSlot(slot)) {
                return false;
            }
        }
        return super.func_146981_a(slotIn, mouseX, mouseY);
    }
    
    protected void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        final GuiModule module = this.getModuleForPoint(mouseX, mouseY);
        if (module != null && module.handleMouseClicked(mouseX, mouseY, mouseButton)) {
            return;
        }
        super.func_73864_a(mouseX, mouseY, mouseButton);
    }
    
    protected void func_146273_a(final int mouseX, final int mouseY, final int clickedMouseButton, final long timeSinceLastClick) {
        final GuiModule module = this.getModuleForPoint(mouseX, mouseY);
        if (module != null && module.handleMouseClickMove(mouseX, mouseY, clickedMouseButton, timeSinceLastClick)) {
            return;
        }
        super.func_146273_a(mouseX, mouseY, clickedMouseButton, timeSinceLastClick);
    }
    
    protected void func_146286_b(final int mouseX, final int mouseY, final int state) {
        final GuiModule module = this.getModuleForPoint(mouseX, mouseY);
        if (module != null && module.handleMouseReleased(mouseX, mouseY, state)) {
            return;
        }
        super.func_146286_b(mouseX, mouseY, state);
    }
    
    protected GuiModule getModuleForPoint(final int x, final int y) {
        for (final GuiModule module : this.modules) {
            if (this.func_146978_c(module.field_147003_i, module.field_147009_r, module.guiRight(), module.guiBottom(), x + this.cornerX, y + this.cornerY)) {
                return module;
            }
        }
        return null;
    }
    
    protected GuiModule getModuleForSlot(final int slotNumber) {
        return this.getModuleForContainer(this.getContainer().getSlotContainer(slotNumber));
    }
    
    protected GuiModule getModuleForContainer(final Container container) {
        for (final GuiModule module : this.modules) {
            if (module.field_147002_h == container) {
                return module;
            }
        }
        return null;
    }
    
    protected ContainerMultiModule getContainer() {
        return (ContainerMultiModule)this.field_147002_h;
    }
    
    static {
        try {
            GuiMultiModule.NEI_Manager = GuiContainer.class.getDeclaredField("manager");
        }
        catch (final NoSuchFieldException e) {
            GuiMultiModule.NEI_Manager = null;
        }
    }
}
