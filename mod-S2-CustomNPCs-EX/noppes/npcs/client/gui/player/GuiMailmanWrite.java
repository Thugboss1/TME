// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.player;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.ChatAllowedCharacters;
import net.minecraft.client.gui.GuiYesNo;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.client.NoppesUtil;
import noppes.npcs.NoppesUtilPlayer;
import noppes.npcs.constants.EnumPlayerPacket;
import noppes.npcs.client.gui.util.GuiNpcButton;
import noppes.npcs.client.gui.util.GuiNpcTextField;
import org.lwjgl.input.Keyboard;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.inventory.Container;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.containers.ContainerMail;
import noppes.npcs.client.gui.util.GuiNpcLabel;
import net.minecraft.client.Minecraft;
import noppes.npcs.controllers.data.PlayerMail;
import net.minecraft.client.gui.GuiScreen;
import noppes.npcs.client.gui.util.GuiButtonNextPage;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiYesNoCallback;
import noppes.npcs.client.gui.util.IGuiClose;
import noppes.npcs.client.gui.util.IGuiError;
import noppes.npcs.client.gui.util.ITextfieldListener;
import noppes.npcs.client.gui.util.GuiContainerNPCInterface;

@SideOnly(Side.CLIENT)
public class GuiMailmanWrite extends GuiContainerNPCInterface implements ITextfieldListener, IGuiError, IGuiClose, GuiYesNoCallback
{
    private static final ResourceLocation bookGuiTextures;
    private static final ResourceLocation bookWidgets;
    private static final ResourceLocation bookInventory;
    private int updateCount;
    private int bookImageWidth;
    private int bookImageHeight;
    private int bookTotalPages;
    private int currPage;
    private NBTTagList bookPages;
    private GuiButtonNextPage buttonNextPage;
    private GuiButtonNextPage buttonPreviousPage;
    private boolean canEdit;
    private boolean canSend;
    private boolean hasSend;
    public static GuiScreen parent;
    public static PlayerMail mail;
    private Minecraft mc;
    private String username;
    private GuiNpcLabel error;
    
    public GuiMailmanWrite(final ContainerMail container, final boolean canEdit, final boolean canSend) {
        super(null, container);
        this.bookImageWidth = 192;
        this.bookImageHeight = 192;
        this.bookTotalPages = 1;
        this.hasSend = false;
        this.mc = Minecraft.func_71410_x();
        this.username = "";
        this.title = "";
        this.canEdit = canEdit;
        this.canSend = canSend;
        if (GuiMailmanWrite.mail.message.func_74764_b("pages")) {
            this.bookPages = GuiMailmanWrite.mail.message.func_150295_c("pages", 8);
        }
        if (this.bookPages != null) {
            this.bookPages = this.bookPages.func_74737_b();
            this.bookTotalPages = this.bookPages.func_74745_c();
            if (this.bookTotalPages < 1) {
                this.bookTotalPages = 1;
            }
        }
        else {
            (this.bookPages = new NBTTagList()).func_74742_a((NBTBase)new NBTTagString(""));
            this.bookTotalPages = 1;
        }
        this.field_146999_f = 360;
        this.field_147000_g = 260;
        this.drawDefaultBackground = false;
        this.closeOnEsc = true;
    }
    
    @Override
    public void func_73876_c() {
        super.func_73876_c();
        ++this.updateCount;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.field_146292_n.clear();
        Keyboard.enableRepeatEvents(true);
        if (this.canEdit && !this.canSend) {
            this.addLabel(new GuiNpcLabel(0, "mailbox.sender", this.field_147003_i + 170, this.field_147009_r + 32, 0));
        }
        else {
            this.addLabel(new GuiNpcLabel(0, "mailbox.username", this.field_147003_i + 170, this.field_147009_r + 32, 0));
        }
        if (this.canEdit && !this.canSend) {
            this.addTextField(new GuiNpcTextField(2, (GuiScreen)this, this.field_146289_q, this.field_147003_i + 170, this.field_147009_r + 42, 114, 20, GuiMailmanWrite.mail.sender));
        }
        else if (this.canEdit) {
            this.addTextField(new GuiNpcTextField(0, (GuiScreen)this, this.field_146289_q, this.field_147003_i + 170, this.field_147009_r + 42, 114, 20, this.username));
        }
        else {
            this.addLabel(new GuiNpcLabel(10, GuiMailmanWrite.mail.sender, this.field_147003_i + 170, this.field_147009_r + 42, 0));
        }
        this.addLabel(new GuiNpcLabel(1, "mailbox.subject", this.field_147003_i + 170, this.field_147009_r + 72, 0));
        if (this.canEdit) {
            this.addTextField(new GuiNpcTextField(1, (GuiScreen)this, this.field_146289_q, this.field_147003_i + 170, this.field_147009_r + 82, 114, 20, GuiMailmanWrite.mail.subject));
        }
        else {
            this.addLabel(new GuiNpcLabel(11, GuiMailmanWrite.mail.subject, this.field_147003_i + 170, this.field_147009_r + 82, 0));
        }
        this.addLabel(this.error = new GuiNpcLabel(2, "", this.field_147003_i + 170, this.field_147009_r + 114, 16711680));
        if (this.canEdit && !this.canSend) {
            this.addButton(new GuiNpcButton(0, this.field_147003_i + 200, this.field_147009_r + 171, 60, 20, "gui.done"));
        }
        else if (this.canEdit) {
            this.addButton(new GuiNpcButton(0, this.field_147003_i + 200, this.field_147009_r + 171, 60, 20, "mailbox.send"));
        }
        if (!this.canEdit && !this.canSend) {
            this.addButton(new GuiNpcButton(4, this.field_147003_i + 200, this.field_147009_r + 171, 60, 20, "selectWorld.deleteButton"));
        }
        if (!this.canEdit || this.canSend) {
            this.addButton(new GuiNpcButton(3, this.field_147003_i + 200, this.field_147009_r + 194, 60, 20, "gui.cancel"));
        }
        this.field_146292_n.add(this.buttonNextPage = new GuiButtonNextPage(1, this.field_147003_i + 120, this.field_147009_r + 156, true));
        this.field_146292_n.add(this.buttonPreviousPage = new GuiButtonNextPage(2, this.field_147003_i + 38, this.field_147009_r + 156, false));
        this.updateButtons();
    }
    
    public void func_146281_b() {
        Keyboard.enableRepeatEvents(false);
    }
    
    private void updateButtons() {
        this.buttonNextPage.setVisible(this.currPage < this.bookTotalPages - 1 || this.canEdit);
        this.buttonPreviousPage.setVisible(this.currPage > 0);
    }
    
    public void func_73878_a(final boolean flag, final int i) {
        if (flag) {
            NoppesUtilPlayer.sendData(EnumPlayerPacket.MailDelete, GuiMailmanWrite.mail.time, GuiMailmanWrite.mail.sender);
            this.close();
        }
        else {
            NoppesUtil.openGUI((EntityPlayer)this.player, this);
        }
    }
    
    @Override
    protected void func_146284_a(final GuiButton par1GuiButton) {
        if (par1GuiButton.field_146124_l) {
            final int id = par1GuiButton.field_146127_k;
            if (id == 0) {
                GuiMailmanWrite.mail.message.func_74782_a("pages", (NBTBase)this.bookPages);
                if (this.canSend) {
                    if (!this.hasSend) {
                        this.hasSend = true;
                        NoppesUtilPlayer.sendData(EnumPlayerPacket.MailSend, this.username, GuiMailmanWrite.mail.writeNBT());
                    }
                }
                else {
                    this.close();
                }
            }
            if (id == 3) {
                this.close();
            }
            if (id == 4) {
                final GuiYesNo guiyesno = new GuiYesNo((GuiYesNoCallback)this, "", I18n.func_74838_a("gui.deleteMessage"), 0);
                this.displayGuiScreen((GuiScreen)guiyesno);
            }
            else if (id == 1) {
                if (this.currPage < this.bookTotalPages - 1) {
                    ++this.currPage;
                }
                else if (this.canEdit) {
                    this.addNewPage();
                    if (this.currPage < this.bookTotalPages - 1) {
                        ++this.currPage;
                    }
                }
            }
            else if (id == 2 && this.currPage > 0) {
                --this.currPage;
            }
            this.updateButtons();
        }
    }
    
    private void addNewPage() {
        if (this.bookPages != null && this.bookPages.func_74745_c() < 50) {
            this.bookPages.func_74742_a((NBTBase)new NBTTagString(""));
            ++this.bookTotalPages;
        }
    }
    
    public void func_73869_a(final char par1, final int par2) {
        if (!GuiNpcTextField.isActive() && this.canEdit) {
            this.keyTypedInBook(par1, par2);
        }
        else {
            super.func_73869_a(par1, par2);
        }
    }
    
    private void keyTypedInBook(final char par1, final int par2) {
        switch (par1) {
            case '\u0016': {
                this.func_74160_b(GuiScreen.func_146277_j());
                return;
            }
            default: {
                switch (par2) {
                    case 14: {
                        final String s = this.func_74158_i();
                        if (s.length() > 0) {
                            this.func_74159_a(s.substring(0, s.length() - 1));
                        }
                        return;
                    }
                    case 28:
                    case 156: {
                        this.func_74160_b("\n");
                        return;
                    }
                    default: {
                        if (ChatAllowedCharacters.func_71566_a(par1)) {
                            this.func_74160_b(Character.toString(par1));
                        }
                        return;
                    }
                }
                break;
            }
        }
    }
    
    private String func_74158_i() {
        if (this.bookPages != null && this.currPage >= 0 && this.currPage < this.bookPages.func_74745_c()) {
            return this.bookPages.func_150307_f(this.currPage);
        }
        return "";
    }
    
    private void func_74159_a(final String par1Str) {
        if (this.bookPages != null && this.currPage >= 0 && this.currPage < this.bookPages.func_74745_c()) {
            this.bookPages.func_150304_a(this.currPage, (NBTBase)new NBTTagString(par1Str));
        }
    }
    
    private void func_74160_b(final String par1Str) {
        final String s1 = this.func_74158_i();
        final String s2 = s1 + par1Str;
        final int i = this.mc.field_71466_p.func_78267_b(s2 + "" + TextFormatting.BLACK + "_", 118);
        if (i <= 118 && s2.length() < 256) {
            this.func_74159_a(s2);
        }
    }
    
    @Override
    public void func_73863_a(final int par1, final int par2, final float par3) {
        this.func_146270_b(0);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.mc.func_110434_K().func_110577_a(GuiMailmanWrite.bookGuiTextures);
        this.func_73729_b(this.field_147003_i + 130, this.field_147009_r + 22, 0, 0, this.bookImageWidth, this.bookImageHeight / 3);
        this.func_73729_b(this.field_147003_i + 130, this.field_147009_r + 22 + this.bookImageHeight / 3, 0, this.bookImageHeight / 2, this.bookImageWidth, this.bookImageHeight / 2);
        this.func_73729_b(this.field_147003_i, this.field_147009_r + 2, 0, 0, this.bookImageWidth, this.bookImageHeight);
        this.mc.func_110434_K().func_110577_a(GuiMailmanWrite.bookInventory);
        this.func_73729_b(this.field_147003_i + 20, this.field_147009_r + 173, 0, 82, 180, 55);
        this.func_73729_b(this.field_147003_i + 20, this.field_147009_r + 228, 0, 140, 180, 28);
        final String s = net.minecraft.client.resources.I18n.func_135052_a("book.pageIndicator", new Object[] { this.currPage + 1, this.bookTotalPages });
        String s2 = "";
        if (this.bookPages != null && this.currPage >= 0 && this.currPage < this.bookPages.func_74745_c()) {
            s2 = this.bookPages.func_150307_f(this.currPage);
        }
        if (this.canEdit) {
            if (this.mc.field_71466_p.func_78260_a()) {
                s2 += "_";
            }
            else if (this.updateCount / 6 % 2 == 0) {
                s2 = s2 + "" + TextFormatting.BLACK + "_";
            }
            else {
                s2 = s2 + "" + TextFormatting.GRAY + "_";
            }
        }
        final int l = this.mc.field_71466_p.func_78256_a(s);
        this.mc.field_71466_p.func_78276_b(s, this.field_147003_i - l + this.bookImageWidth - 44, this.field_147009_r + 18, 0);
        this.mc.field_71466_p.func_78279_b(s2, this.field_147003_i + 36, this.field_147009_r + 18 + 16, 116, 0);
        this.func_73733_a(this.field_147003_i + 175, this.field_147009_r + 136, this.field_147003_i + 269, this.field_147009_r + 154, -1072689136, -804253680);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.mc.func_110434_K().func_110577_a(GuiMailmanWrite.bookWidgets);
        for (int i = 0; i < 4; ++i) {
            this.func_73729_b(this.field_147003_i + 175 + i * 24, this.field_147009_r + 134, 0, 22, 24, 24);
        }
        super.func_73863_a(par1, par2, par3);
    }
    
    @Override
    public void close() {
        this.mc.func_147108_a(GuiMailmanWrite.parent);
        GuiMailmanWrite.parent = null;
        GuiMailmanWrite.mail = new PlayerMail();
    }
    
    @Override
    public void unFocused(final GuiNpcTextField textField) {
        if (textField.field_175208_g == 0) {
            this.username = textField.func_146179_b();
        }
        if (textField.field_175208_g == 1) {
            GuiMailmanWrite.mail.subject = textField.func_146179_b();
        }
        if (textField.field_175208_g == 2) {
            GuiMailmanWrite.mail.sender = textField.func_146179_b();
        }
    }
    
    @Override
    public void setError(final int i, final NBTTagCompound data) {
        if (i == 0) {
            this.error.label = I18n.func_74838_a("mailbox.errorUsername");
        }
        if (i == 1) {
            this.error.label = I18n.func_74838_a("mailbox.errorSubject");
        }
        this.hasSend = false;
    }
    
    @Override
    public void setClose(final int i, final NBTTagCompound data) {
        this.player.func_145747_a((ITextComponent)new TextComponentTranslation("mailbox.succes", new Object[] { data.func_74779_i("username") }));
    }
    
    @Override
    public void save() {
    }
    
    static {
        bookGuiTextures = new ResourceLocation("textures/gui/book.png");
        bookWidgets = new ResourceLocation("textures/gui/widgets.png");
        bookInventory = new ResourceLocation("textures/gui/container/inventory.png");
        GuiMailmanWrite.mail = new PlayerMail();
    }
}
