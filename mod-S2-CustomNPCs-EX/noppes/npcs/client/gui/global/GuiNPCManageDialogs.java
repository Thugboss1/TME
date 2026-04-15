// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.global;

import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.client.NoppesUtil;
import noppes.npcs.client.gui.util.GuiNpcTextField;
import noppes.npcs.client.Client;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.constants.EnumPacketServer;
import net.minecraft.client.gui.GuiYesNo;
import noppes.npcs.client.gui.util.SubGuiInterface;
import noppes.npcs.client.gui.SubGuiEditText;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.client.gui.GuiButton;
import java.util.Iterator;
import java.util.List;
import com.google.common.collect.Lists;
import noppes.npcs.controllers.DialogController;
import noppes.npcs.client.gui.util.GuiNpcButton;
import noppes.npcs.client.gui.util.GuiNpcLabel;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.client.gui.GuiScreen;
import noppes.npcs.client.gui.util.GuiCustomScroll;
import noppes.npcs.controllers.data.Dialog;
import noppes.npcs.controllers.data.DialogCategory;
import java.util.HashMap;
import net.minecraft.client.gui.GuiYesNoCallback;
import noppes.npcs.client.gui.util.ICustomScrollListener;
import noppes.npcs.client.gui.util.ISubGuiListener;
import noppes.npcs.client.gui.util.GuiNPCInterface2;

public class GuiNPCManageDialogs extends GuiNPCInterface2 implements ISubGuiListener, ICustomScrollListener, GuiYesNoCallback
{
    private HashMap<String, DialogCategory> categoryData;
    private HashMap<String, Dialog> dialogData;
    private GuiCustomScroll scrollCategories;
    private GuiCustomScroll scrollDialogs;
    public static GuiScreen Instance;
    private DialogCategory selectedCategory;
    private Dialog selectedDialog;
    
    public GuiNPCManageDialogs(final EntityNPCInterface npc) {
        super(npc);
        this.categoryData = new HashMap<String, DialogCategory>();
        this.dialogData = new HashMap<String, Dialog>();
        GuiNPCManageDialogs.Instance = this;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.addLabel(new GuiNpcLabel(0, "gui.categories", this.guiLeft + 8, this.guiTop + 4));
        this.addLabel(new GuiNpcLabel(1, "dialog.dialogs", this.guiLeft + 175, this.guiTop + 4));
        this.addLabel(new GuiNpcLabel(3, "dialog.dialogs", this.guiLeft + 356, this.guiTop + 8));
        this.addButton(new GuiNpcButton(13, this.guiLeft + 356, this.guiTop + 18, 58, 20, "selectServer.edit", this.selectedDialog != null));
        this.addButton(new GuiNpcButton(12, this.guiLeft + 356, this.guiTop + 41, 58, 20, "gui.remove", this.selectedDialog != null));
        this.addButton(new GuiNpcButton(11, this.guiLeft + 356, this.guiTop + 64, 58, 20, "gui.add", this.selectedCategory != null));
        this.addLabel(new GuiNpcLabel(2, "gui.categories", this.guiLeft + 356, this.guiTop + 110));
        this.addButton(new GuiNpcButton(3, this.guiLeft + 356, this.guiTop + 120, 58, 20, "selectServer.edit", this.selectedCategory != null));
        this.addButton(new GuiNpcButton(2, this.guiLeft + 356, this.guiTop + 143, 58, 20, "gui.remove", this.selectedCategory != null));
        this.addButton(new GuiNpcButton(1, this.guiLeft + 356, this.guiTop + 166, 58, 20, "gui.add"));
        final HashMap<String, DialogCategory> categoryData = new HashMap<String, DialogCategory>();
        final HashMap<String, Dialog> dialogData = new HashMap<String, Dialog>();
        for (final DialogCategory category : DialogController.instance.categories.values()) {
            categoryData.put(category.title, category);
        }
        this.categoryData = categoryData;
        if (this.selectedCategory != null) {
            for (final Dialog dialog : this.selectedCategory.dialogs.values()) {
                dialogData.put(dialog.title, dialog);
            }
        }
        this.dialogData = dialogData;
        if (this.scrollCategories == null) {
            (this.scrollCategories = new GuiCustomScroll(this, 0)).setSize(170, 200);
        }
        this.scrollCategories.setList(Lists.newArrayList((Iterable)categoryData.keySet()));
        this.scrollCategories.guiLeft = this.guiLeft + 4;
        this.scrollCategories.guiTop = this.guiTop + 14;
        this.addScroll(this.scrollCategories);
        if (this.scrollDialogs == null) {
            (this.scrollDialogs = new GuiCustomScroll(this, 1)).setSize(170, 200);
        }
        this.scrollDialogs.setList(Lists.newArrayList((Iterable)dialogData.keySet()));
        this.scrollDialogs.guiLeft = this.guiLeft + 175;
        this.scrollDialogs.guiTop = this.guiTop + 14;
        this.addScroll(this.scrollDialogs);
    }
    
    public void buttonEvent(final GuiButton guibutton) {
        final GuiNpcButton button = (GuiNpcButton)guibutton;
        if (button.field_146127_k == 1) {
            this.setSubGui(new SubGuiEditText(1, I18n.func_74838_a("gui.new")));
        }
        if (button.field_146127_k == 2) {
            final GuiYesNo guiyesno = new GuiYesNo((GuiYesNoCallback)this, this.selectedCategory.title, I18n.func_74838_a("gui.deleteMessage"), 2);
            this.displayGuiScreen((GuiScreen)guiyesno);
        }
        if (button.field_146127_k == 3) {
            this.setSubGui(new SubGuiEditText(3, this.selectedCategory.title));
        }
        if (button.field_146127_k == 11) {
            this.setSubGui(new SubGuiEditText(11, I18n.func_74838_a("gui.new")));
        }
        if (button.field_146127_k == 12) {
            final GuiYesNo guiyesno = new GuiYesNo((GuiYesNoCallback)this, this.selectedDialog.title, I18n.func_74838_a("gui.deleteMessage"), 12);
            this.displayGuiScreen((GuiScreen)guiyesno);
        }
        if (button.field_146127_k == 13) {
            this.setSubGui(new GuiDialogEdit(this.selectedDialog));
        }
    }
    
    @Override
    public void subGuiClosed(final SubGuiInterface subgui) {
        if (subgui instanceof SubGuiEditText && ((SubGuiEditText)subgui).cancelled) {
            return;
        }
        if (subgui.id == 1) {
            final DialogCategory category = new DialogCategory();
            category.title = ((SubGuiEditText)subgui).text;
            while (DialogController.instance.containsCategoryName(category)) {
                final StringBuilder sb = new StringBuilder();
                final DialogCategory dialogCategory = category;
                dialogCategory.title = sb.append(dialogCategory.title).append("_").toString();
            }
            Client.sendData(EnumPacketServer.DialogCategorySave, category.writeNBT(new NBTTagCompound()));
        }
        if (subgui.id == 3) {
            this.selectedCategory.title = ((SubGuiEditText)subgui).text;
            while (DialogController.instance.containsCategoryName(this.selectedCategory)) {
                final StringBuilder sb2 = new StringBuilder();
                final DialogCategory selectedCategory = this.selectedCategory;
                selectedCategory.title = sb2.append(selectedCategory.title).append("_").toString();
            }
            Client.sendData(EnumPacketServer.DialogCategorySave, this.selectedCategory.writeNBT(new NBTTagCompound()));
        }
        if (subgui.id == 11) {
            final Dialog dialog = new Dialog(this.selectedCategory);
            dialog.title = ((SubGuiEditText)subgui).text;
            while (DialogController.instance.containsDialogName(this.selectedCategory, dialog)) {
                final StringBuilder sb3 = new StringBuilder();
                final Dialog dialog2 = dialog;
                dialog2.title = sb3.append(dialog2.title).append("_").toString();
            }
            Client.sendData(EnumPacketServer.DialogSave, this.selectedCategory.id, dialog.writeToNBT(new NBTTagCompound()));
        }
        if (subgui instanceof GuiDialogEdit) {
            this.func_73866_w_();
        }
    }
    
    @Override
    public void scrollClicked(final int i, final int j, final int k, final GuiCustomScroll guiCustomScroll) {
        if (guiCustomScroll.id == 0) {
            this.selectedCategory = this.categoryData.get(this.scrollCategories.getSelected());
            this.selectedDialog = null;
            this.scrollDialogs.selected = -1;
        }
        if (guiCustomScroll.id == 1) {
            this.selectedDialog = this.dialogData.get(this.scrollDialogs.getSelected());
        }
        this.func_73866_w_();
    }
    
    @Override
    public void scrollDoubleClicked(final String selection, final GuiCustomScroll scroll) {
        if (this.selectedDialog != null && scroll.id == 1) {
            this.setSubGui(new GuiDialogEdit(this.selectedDialog));
        }
    }
    
    public void close() {
        super.close();
    }
    
    @Override
    public void save() {
        GuiNpcTextField.unfocus();
    }
    
    public void func_73878_a(final boolean result, final int id) {
        NoppesUtil.openGUI((EntityPlayer)this.player, this);
        if (!result) {
            return;
        }
        if (id == 2) {
            Client.sendData(EnumPacketServer.DialogCategoryRemove, this.selectedCategory.id);
        }
        if (id == 12) {
            Client.sendData(EnumPacketServer.DialogRemove, this.selectedDialog.id);
        }
    }
}
