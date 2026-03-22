package app.hearthealth;

import android.os.Bundle;
import androidx.fragment.app.FragmentTransaction;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.AppInventorCompatActivity;
import com.google.appinventor.components.runtime.Button;
import com.google.appinventor.components.runtime.Component;
import com.google.appinventor.components.runtime.EventDispatcher;
import com.google.appinventor.components.runtime.Form;
import com.google.appinventor.components.runtime.HandlesEventDispatching;
import com.google.appinventor.components.runtime.HorizontalArrangement;
import com.google.appinventor.components.runtime.Image;
import com.google.appinventor.components.runtime.Label;
import com.google.appinventor.components.runtime.TextBox;
import com.google.appinventor.components.runtime.TinyDB;
import com.google.appinventor.components.runtime.VerticalArrangement;
import com.google.appinventor.components.runtime.errors.PermissionException;
import com.google.appinventor.components.runtime.errors.StopBlocksExecution;
import com.google.appinventor.components.runtime.errors.YailRuntimeError;
import com.google.appinventor.components.runtime.util.RetValManager;
import com.google.appinventor.components.runtime.util.RuntimeErrorAlert;
import com.google.youngandroid.runtime;
import gnu.expr.Language;
import gnu.expr.ModuleBody;
import gnu.expr.ModuleInfo;
import gnu.expr.ModuleMethod;
import gnu.kawa.functions.AddOp;
import gnu.kawa.functions.Apply;
import gnu.kawa.functions.Format;
import gnu.kawa.functions.GetNamedPart;
import gnu.kawa.functions.IsEqual;
import gnu.kawa.reflect.Invoke;
import gnu.kawa.reflect.SlotGet;
import gnu.kawa.reflect.SlotSet;
import gnu.lists.Consumer;
import gnu.lists.FString;
import gnu.lists.LList;
import gnu.lists.Pair;
import gnu.lists.PairWithPosition;
import gnu.lists.VoidConsumer;
import gnu.mapping.CallContext;
import gnu.mapping.Environment;
import gnu.mapping.SimpleSymbol;
import gnu.mapping.Symbol;
import gnu.mapping.Values;
import gnu.mapping.WrongType;
import gnu.math.IntNum;
import kawa.lang.Promise;
import kawa.lib.lists;
import kawa.lib.misc;
import kawa.lib.strings;
import kawa.standard.Scheme;

/* compiled from: Screen2.yail */
public class Screen2 extends Form implements Runnable {
    static final SimpleSymbol Lit0 = ((SimpleSymbol) new SimpleSymbol("Screen2").readResolve());
    static final SimpleSymbol Lit1 = ((SimpleSymbol) new SimpleSymbol("getMessage").readResolve());
    static final SimpleSymbol Lit10 = ((SimpleSymbol) new SimpleSymbol("Sizing").readResolve());
    static final PairWithPosition Lit100;
    static final SimpleSymbol Lit101 = ((SimpleSymbol) new SimpleSymbol("Button6$Click").readResolve());
    static final FString Lit102 = new FString("com.google.appinventor.components.runtime.Label");
    static final SimpleSymbol Lit103 = ((SimpleSymbol) new SimpleSymbol("Label19").readResolve());
    static final IntNum Lit104;
    static final FString Lit105 = new FString("com.google.appinventor.components.runtime.Label");
    static final FString Lit106 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final SimpleSymbol Lit107 = ((SimpleSymbol) new SimpleSymbol("HorizontalArrangement6").readResolve());
    static final FString Lit108 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final FString Lit109 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit11 = ((SimpleSymbol) new SimpleSymbol("Theme").readResolve());
    static final SimpleSymbol Lit110 = ((SimpleSymbol) new SimpleSymbol("Button7").readResolve());
    static final FString Lit111 = new FString("com.google.appinventor.components.runtime.Button");
    static final PairWithPosition Lit112;
    static final SimpleSymbol Lit113 = ((SimpleSymbol) new SimpleSymbol("Button7$Click").readResolve());
    static final FString Lit114 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit115 = ((SimpleSymbol) new SimpleSymbol("Button8").readResolve());
    static final FString Lit116 = new FString("com.google.appinventor.components.runtime.Button");
    static final PairWithPosition Lit117;
    static final SimpleSymbol Lit118 = ((SimpleSymbol) new SimpleSymbol("Button8$Click").readResolve());
    static final FString Lit119 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit12 = ((SimpleSymbol) new SimpleSymbol("Title").readResolve());
    static final SimpleSymbol Lit120 = ((SimpleSymbol) new SimpleSymbol("Button9").readResolve());
    static final FString Lit121 = new FString("com.google.appinventor.components.runtime.Button");
    static final PairWithPosition Lit122;
    static final SimpleSymbol Lit123 = ((SimpleSymbol) new SimpleSymbol("Button9$Click").readResolve());
    static final FString Lit124 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit125 = ((SimpleSymbol) new SimpleSymbol("Button10").readResolve());
    static final FString Lit126 = new FString("com.google.appinventor.components.runtime.Button");
    static final PairWithPosition Lit127;
    static final SimpleSymbol Lit128 = ((SimpleSymbol) new SimpleSymbol("Label20").readResolve());
    static final SimpleSymbol Lit129 = ((SimpleSymbol) new SimpleSymbol("Button10$Click").readResolve());
    static final FString Lit13 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
    static final FString Lit130 = new FString("com.google.appinventor.components.runtime.Label");
    static final FString Lit131 = new FString("com.google.appinventor.components.runtime.Label");
    static final FString Lit132 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit133 = ((SimpleSymbol) new SimpleSymbol("Button43").readResolve());
    static final IntNum Lit134;
    static final SimpleSymbol Lit135 = ((SimpleSymbol) new SimpleSymbol("Shape").readResolve());
    static final IntNum Lit136;
    static final FString Lit137 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit138 = ((SimpleSymbol) new SimpleSymbol(TinyDB.DEFAULT_NAMESPACE).readResolve());
    static final SimpleSymbol Lit139 = ((SimpleSymbol) new SimpleSymbol("StoreValue").readResolve());
    static final SimpleSymbol Lit14 = ((SimpleSymbol) new SimpleSymbol("VerticalArrangement1").readResolve());
    static final PairWithPosition Lit140;
    static final PairWithPosition Lit141;
    static final SimpleSymbol Lit142 = ((SimpleSymbol) new SimpleSymbol("Button43$Click").readResolve());
    static final FString Lit143 = new FString("com.google.appinventor.components.runtime.TinyDB");
    static final FString Lit144 = new FString("com.google.appinventor.components.runtime.TinyDB");
    static final SimpleSymbol Lit145 = ((SimpleSymbol) new SimpleSymbol("get-simple-name").readResolve());
    static final SimpleSymbol Lit146 = ((SimpleSymbol) new SimpleSymbol("android-log-form").readResolve());
    static final SimpleSymbol Lit147 = ((SimpleSymbol) new SimpleSymbol("add-to-form-environment").readResolve());
    static final SimpleSymbol Lit148 = ((SimpleSymbol) new SimpleSymbol("lookup-in-form-environment").readResolve());
    static final SimpleSymbol Lit149 = ((SimpleSymbol) new SimpleSymbol("is-bound-in-form-environment").readResolve());
    static final SimpleSymbol Lit15 = ((SimpleSymbol) new SimpleSymbol("BackgroundColor").readResolve());
    static final SimpleSymbol Lit150 = ((SimpleSymbol) new SimpleSymbol("add-to-global-var-environment").readResolve());
    static final SimpleSymbol Lit151 = ((SimpleSymbol) new SimpleSymbol("add-to-events").readResolve());
    static final SimpleSymbol Lit152 = ((SimpleSymbol) new SimpleSymbol("add-to-components").readResolve());
    static final SimpleSymbol Lit153 = ((SimpleSymbol) new SimpleSymbol("add-to-global-vars").readResolve());
    static final SimpleSymbol Lit154 = ((SimpleSymbol) new SimpleSymbol("add-to-form-do-after-creation").readResolve());
    static final SimpleSymbol Lit155 = ((SimpleSymbol) new SimpleSymbol("send-error").readResolve());
    static final SimpleSymbol Lit156 = ((SimpleSymbol) new SimpleSymbol("dispatchEvent").readResolve());
    static final SimpleSymbol Lit157 = ((SimpleSymbol) new SimpleSymbol("dispatchGenericEvent").readResolve());
    static final SimpleSymbol Lit158 = ((SimpleSymbol) new SimpleSymbol("lookup-handler").readResolve());
    static final IntNum Lit16;
    static final SimpleSymbol Lit17;
    static final SimpleSymbol Lit18 = ((SimpleSymbol) new SimpleSymbol("Height").readResolve());
    static final IntNum Lit19 = IntNum.make(-1100);
    static final SimpleSymbol Lit2 = ((SimpleSymbol) new SimpleSymbol("*the-null-value*").readResolve());
    static final SimpleSymbol Lit20 = ((SimpleSymbol) new SimpleSymbol("Width").readResolve());
    static final IntNum Lit21 = IntNum.make(-1100);
    static final FString Lit22 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
    static final FString Lit23 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final SimpleSymbol Lit24 = ((SimpleSymbol) new SimpleSymbol("HorizontalArrangement1").readResolve());
    static final FString Lit25 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final FString Lit26 = new FString("com.google.appinventor.components.runtime.Label");
    static final SimpleSymbol Lit27 = ((SimpleSymbol) new SimpleSymbol("Label1").readResolve());
    static final SimpleSymbol Lit28 = ((SimpleSymbol) new SimpleSymbol("Text").readResolve());
    static final FString Lit29 = new FString("com.google.appinventor.components.runtime.Label");
    static final SimpleSymbol Lit3 = ((SimpleSymbol) new SimpleSymbol("g$value").readResolve());
    static final FString Lit30 = new FString("com.google.appinventor.components.runtime.TextBox");
    static final SimpleSymbol Lit31 = ((SimpleSymbol) new SimpleSymbol("TextBox1").readResolve());
    static final SimpleSymbol Lit32 = ((SimpleSymbol) new SimpleSymbol("NumbersOnly").readResolve());
    static final FString Lit33 = new FString("com.google.appinventor.components.runtime.TextBox");
    static final FString Lit34 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final SimpleSymbol Lit35 = ((SimpleSymbol) new SimpleSymbol("HorizontalArrangement3").readResolve());
    static final FString Lit36 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final FString Lit37 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final SimpleSymbol Lit38 = ((SimpleSymbol) new SimpleSymbol("HorizontalArrangement2").readResolve());
    static final FString Lit39 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final IntNum Lit4 = IntNum.make(0);
    static final FString Lit40 = new FString("com.google.appinventor.components.runtime.Label");
    static final SimpleSymbol Lit41 = ((SimpleSymbol) new SimpleSymbol("Label2").readResolve());
    static final FString Lit42 = new FString("com.google.appinventor.components.runtime.Label");
    static final FString Lit43 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit44 = ((SimpleSymbol) new SimpleSymbol("Button1").readResolve());
    static final FString Lit45 = new FString("com.google.appinventor.components.runtime.Button");
    static final FString Lit46 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit47 = ((SimpleSymbol) new SimpleSymbol("Button2").readResolve());
    static final FString Lit48 = new FString("com.google.appinventor.components.runtime.Button");
    static final FString Lit49 = new FString("com.google.appinventor.components.runtime.Image");
    static final SimpleSymbol Lit5 = ((SimpleSymbol) new SimpleSymbol("AppName").readResolve());
    static final SimpleSymbol Lit50 = ((SimpleSymbol) new SimpleSymbol("Image1").readResolve());
    static final IntNum Lit51 = IntNum.make(-1025);
    static final SimpleSymbol Lit52 = ((SimpleSymbol) new SimpleSymbol("Picture").readResolve());
    static final IntNum Lit53 = IntNum.make(-1100);
    static final FString Lit54 = new FString("com.google.appinventor.components.runtime.Image");
    static final FString Lit55 = new FString("com.google.appinventor.components.runtime.Label");
    static final SimpleSymbol Lit56 = ((SimpleSymbol) new SimpleSymbol("Label6").readResolve());
    static final IntNum Lit57;
    static final SimpleSymbol Lit58 = ((SimpleSymbol) new SimpleSymbol("FontBold").readResolve());
    static final SimpleSymbol Lit59 = ((SimpleSymbol) new SimpleSymbol("FontSize").readResolve());
    static final SimpleSymbol Lit6;
    static final IntNum Lit60 = IntNum.make(16);
    static final SimpleSymbol Lit61 = ((SimpleSymbol) new SimpleSymbol("TextColor").readResolve());
    static final IntNum Lit62;
    static final FString Lit63 = new FString("com.google.appinventor.components.runtime.Label");
    static final FString Lit64 = new FString("com.google.appinventor.components.runtime.Label");
    static final SimpleSymbol Lit65 = ((SimpleSymbol) new SimpleSymbol("Label18").readResolve());
    static final FString Lit66 = new FString("com.google.appinventor.components.runtime.Label");
    static final FString Lit67 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final SimpleSymbol Lit68 = ((SimpleSymbol) new SimpleSymbol("HorizontalArrangement4").readResolve());
    static final FString Lit69 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final SimpleSymbol Lit7 = ((SimpleSymbol) new SimpleSymbol("ScreenOrientation").readResolve());
    static final FString Lit70 = new FString("com.google.appinventor.components.runtime.Label");
    static final SimpleSymbol Lit71 = ((SimpleSymbol) new SimpleSymbol("Label4").readResolve());
    static final IntNum Lit72;
    static final FString Lit73 = new FString("com.google.appinventor.components.runtime.Label");
    static final FString Lit74 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final SimpleSymbol Lit75 = ((SimpleSymbol) new SimpleSymbol("HorizontalArrangement5").readResolve());
    static final FString Lit76 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final FString Lit77 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit78 = ((SimpleSymbol) new SimpleSymbol("Button3").readResolve());
    static final IntNum Lit79 = IntNum.make(-2);
    static final SimpleSymbol Lit8 = ((SimpleSymbol) new SimpleSymbol("ShowListsAsJson").readResolve());
    static final FString Lit80 = new FString("com.google.appinventor.components.runtime.Button");
    static final IntNum Lit81 = IntNum.make(3);
    static final PairWithPosition Lit82;
    static final SimpleSymbol Lit83 = ((SimpleSymbol) new SimpleSymbol("Button3$Click").readResolve());
    static final SimpleSymbol Lit84 = ((SimpleSymbol) new SimpleSymbol("Click").readResolve());
    static final FString Lit85 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit86 = ((SimpleSymbol) new SimpleSymbol("Button4").readResolve());
    static final FString Lit87 = new FString("com.google.appinventor.components.runtime.Button");
    static final IntNum Lit88 = IntNum.make(2);
    static final PairWithPosition Lit89;
    static final SimpleSymbol Lit9 = ((SimpleSymbol) new SimpleSymbol(PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN).readResolve());
    static final SimpleSymbol Lit90 = ((SimpleSymbol) new SimpleSymbol("Button4$Click").readResolve());
    static final FString Lit91 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit92 = ((SimpleSymbol) new SimpleSymbol("Button5").readResolve());
    static final FString Lit93 = new FString("com.google.appinventor.components.runtime.Button");
    static final IntNum Lit94 = IntNum.make(1);
    static final PairWithPosition Lit95;
    static final SimpleSymbol Lit96 = ((SimpleSymbol) new SimpleSymbol("Button5$Click").readResolve());
    static final FString Lit97 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit98 = ((SimpleSymbol) new SimpleSymbol("Button6").readResolve());
    static final FString Lit99 = new FString("com.google.appinventor.components.runtime.Button");
    public static Screen2 Screen2;
    static final ModuleMethod lambda$Fn1 = null;
    static final ModuleMethod lambda$Fn10 = null;
    static final ModuleMethod lambda$Fn11 = null;
    static final ModuleMethod lambda$Fn12 = null;
    static final ModuleMethod lambda$Fn13 = null;
    static final ModuleMethod lambda$Fn14 = null;
    static final ModuleMethod lambda$Fn15 = null;
    static final ModuleMethod lambda$Fn16 = null;
    static final ModuleMethod lambda$Fn17 = null;
    static final ModuleMethod lambda$Fn18 = null;
    static final ModuleMethod lambda$Fn19 = null;
    static final ModuleMethod lambda$Fn2 = null;
    static final ModuleMethod lambda$Fn20 = null;
    static final ModuleMethod lambda$Fn21 = null;
    static final ModuleMethod lambda$Fn22 = null;
    static final ModuleMethod lambda$Fn23 = null;
    static final ModuleMethod lambda$Fn24 = null;
    static final ModuleMethod lambda$Fn25 = null;
    static final ModuleMethod lambda$Fn26 = null;
    static final ModuleMethod lambda$Fn27 = null;
    static final ModuleMethod lambda$Fn28 = null;
    static final ModuleMethod lambda$Fn29 = null;
    static final ModuleMethod lambda$Fn3 = null;
    static final ModuleMethod lambda$Fn30 = null;
    static final ModuleMethod lambda$Fn31 = null;
    static final ModuleMethod lambda$Fn32 = null;
    static final ModuleMethod lambda$Fn33 = null;
    static final ModuleMethod lambda$Fn34 = null;
    static final ModuleMethod lambda$Fn35 = null;
    static final ModuleMethod lambda$Fn36 = null;
    static final ModuleMethod lambda$Fn37 = null;
    static final ModuleMethod lambda$Fn38 = null;
    static final ModuleMethod lambda$Fn39 = null;
    static final ModuleMethod lambda$Fn4 = null;
    static final ModuleMethod lambda$Fn40 = null;
    static final ModuleMethod lambda$Fn41 = null;
    static final ModuleMethod lambda$Fn5 = null;
    static final ModuleMethod lambda$Fn6 = null;
    static final ModuleMethod lambda$Fn7 = null;
    static final ModuleMethod lambda$Fn8 = null;
    static final ModuleMethod lambda$Fn9 = null;
    public Boolean $Stdebug$Mnform$St;
    public final ModuleMethod $define;
    public Button Button1;
    public Button Button10;
    public final ModuleMethod Button10$Click;
    public Button Button2;
    public Button Button3;
    public final ModuleMethod Button3$Click;
    public Button Button4;
    public final ModuleMethod Button4$Click;
    public Button Button43;
    public final ModuleMethod Button43$Click;
    public Button Button5;
    public final ModuleMethod Button5$Click;
    public Button Button6;
    public final ModuleMethod Button6$Click;
    public Button Button7;
    public final ModuleMethod Button7$Click;
    public Button Button8;
    public final ModuleMethod Button8$Click;
    public Button Button9;
    public final ModuleMethod Button9$Click;
    public HorizontalArrangement HorizontalArrangement1;
    public HorizontalArrangement HorizontalArrangement2;
    public HorizontalArrangement HorizontalArrangement3;
    public HorizontalArrangement HorizontalArrangement4;
    public HorizontalArrangement HorizontalArrangement5;
    public HorizontalArrangement HorizontalArrangement6;
    public Image Image1;
    public Label Label1;
    public Label Label18;
    public Label Label19;
    public Label Label2;
    public Label Label20;
    public Label Label4;
    public Label Label6;
    public TextBox TextBox1;
    public TinyDB TinyDB1;
    public VerticalArrangement VerticalArrangement1;
    public final ModuleMethod add$Mnto$Mncomponents;
    public final ModuleMethod add$Mnto$Mnevents;
    public final ModuleMethod add$Mnto$Mnform$Mndo$Mnafter$Mncreation;
    public final ModuleMethod add$Mnto$Mnform$Mnenvironment;
    public final ModuleMethod add$Mnto$Mnglobal$Mnvar$Mnenvironment;
    public final ModuleMethod add$Mnto$Mnglobal$Mnvars;
    public final ModuleMethod android$Mnlog$Mnform;
    public LList components$Mnto$Mncreate;
    public final ModuleMethod dispatchEvent;
    public final ModuleMethod dispatchGenericEvent;
    public LList events$Mnto$Mnregister;
    public LList form$Mndo$Mnafter$Mncreation;
    public Environment form$Mnenvironment;
    public Symbol form$Mnname$Mnsymbol;
    public final ModuleMethod get$Mnsimple$Mnname;
    public Environment global$Mnvar$Mnenvironment;
    public LList global$Mnvars$Mnto$Mncreate;
    public final ModuleMethod is$Mnbound$Mnin$Mnform$Mnenvironment;
    public final ModuleMethod lookup$Mnhandler;
    public final ModuleMethod lookup$Mnin$Mnform$Mnenvironment;
    public final ModuleMethod onCreate;
    public final ModuleMethod process$Mnexception;
    public final ModuleMethod send$Mnerror;

    static {
        SimpleSymbol simpleSymbol = (SimpleSymbol) new SimpleSymbol(PropertyTypeConstants.PROPERTY_TYPE_TEXT).readResolve();
        Lit6 = simpleSymbol;
        Lit141 = PairWithPosition.make(simpleSymbol, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen2.yail", 970934);
        Lit140 = PairWithPosition.make(simpleSymbol, PairWithPosition.make((SimpleSymbol) new SimpleSymbol("any").readResolve(), LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen2.yail", 970856), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen2.yail", 970850);
        int[] iArr = new int[2];
        iArr[0] = -1;
        Lit136 = IntNum.make(iArr);
        int[] iArr2 = new int[2];
        iArr2[0] = -16777216;
        Lit134 = IntNum.make(iArr2);
        SimpleSymbol simpleSymbol2 = (SimpleSymbol) new SimpleSymbol("number").readResolve();
        Lit17 = simpleSymbol2;
        Lit127 = PairWithPosition.make(simpleSymbol2, PairWithPosition.make(simpleSymbol2, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen2.yail", 888929), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen2.yail", 888921);
        Lit122 = PairWithPosition.make(simpleSymbol2, PairWithPosition.make(simpleSymbol2, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen2.yail", 852065), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen2.yail", 852057);
        Lit117 = PairWithPosition.make(simpleSymbol2, PairWithPosition.make(simpleSymbol2, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen2.yail", 815201), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen2.yail", 815193);
        Lit112 = PairWithPosition.make(simpleSymbol2, PairWithPosition.make(simpleSymbol2, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen2.yail", 778337), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen2.yail", 778329);
        int[] iArr3 = new int[2];
        iArr3[0] = -1;
        Lit104 = IntNum.make(iArr3);
        Lit100 = PairWithPosition.make(simpleSymbol2, PairWithPosition.make(simpleSymbol2, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen2.yail", 684113), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen2.yail", 684105);
        Lit95 = PairWithPosition.make(simpleSymbol2, PairWithPosition.make(simpleSymbol2, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen2.yail", 647249), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen2.yail", 647241);
        Lit89 = PairWithPosition.make(simpleSymbol2, PairWithPosition.make(simpleSymbol2, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen2.yail", 610385), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen2.yail", 610377);
        Lit82 = PairWithPosition.make(simpleSymbol2, PairWithPosition.make(simpleSymbol2, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen2.yail", 573521), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen2.yail", 573513);
        int[] iArr4 = new int[2];
        iArr4[0] = -1;
        Lit72 = IntNum.make(iArr4);
        int[] iArr5 = new int[2];
        iArr5[0] = -1;
        Lit62 = IntNum.make(iArr5);
        int[] iArr6 = new int[2];
        iArr6[0] = -16777216;
        Lit57 = IntNum.make(iArr6);
        int[] iArr7 = new int[2];
        iArr7[0] = -1381740033;
        Lit16 = IntNum.make(iArr7);
    }

    public Screen2() {
        ModuleInfo.register(this);
        frame frame2 = new frame();
        frame2.$main = this;
        this.get$Mnsimple$Mnname = new ModuleMethod(frame2, 1, Lit145, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.onCreate = new ModuleMethod(frame2, 2, "onCreate", FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.android$Mnlog$Mnform = new ModuleMethod(frame2, 3, Lit146, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.add$Mnto$Mnform$Mnenvironment = new ModuleMethod(frame2, 4, Lit147, 8194);
        this.lookup$Mnin$Mnform$Mnenvironment = new ModuleMethod(frame2, 5, Lit148, 8193);
        this.is$Mnbound$Mnin$Mnform$Mnenvironment = new ModuleMethod(frame2, 7, Lit149, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.add$Mnto$Mnglobal$Mnvar$Mnenvironment = new ModuleMethod(frame2, 8, Lit150, 8194);
        this.add$Mnto$Mnevents = new ModuleMethod(frame2, 9, Lit151, 8194);
        this.add$Mnto$Mncomponents = new ModuleMethod(frame2, 10, Lit152, 16388);
        this.add$Mnto$Mnglobal$Mnvars = new ModuleMethod(frame2, 11, Lit153, 8194);
        this.add$Mnto$Mnform$Mndo$Mnafter$Mncreation = new ModuleMethod(frame2, 12, Lit154, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.send$Mnerror = new ModuleMethod(frame2, 13, Lit155, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.process$Mnexception = new ModuleMethod(frame2, 14, "process-exception", FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.dispatchEvent = new ModuleMethod(frame2, 15, Lit156, 16388);
        this.dispatchGenericEvent = new ModuleMethod(frame2, 16, Lit157, 16388);
        this.lookup$Mnhandler = new ModuleMethod(frame2, 17, Lit158, 8194);
        ModuleMethod moduleMethod = new ModuleMethod(frame2, 18, (Object) null, 0);
        moduleMethod.setProperty("source-location", "/tmp/runtime11893479402639036096.scm:634");
        lambda$Fn1 = moduleMethod;
        this.$define = new ModuleMethod(frame2, 19, "$define", 0);
        lambda$Fn2 = new ModuleMethod(frame2, 20, (Object) null, 0);
        lambda$Fn3 = new ModuleMethod(frame2, 21, (Object) null, 0);
        lambda$Fn4 = new ModuleMethod(frame2, 22, (Object) null, 0);
        lambda$Fn5 = new ModuleMethod(frame2, 23, (Object) null, 0);
        lambda$Fn6 = new ModuleMethod(frame2, 24, (Object) null, 0);
        lambda$Fn7 = new ModuleMethod(frame2, 25, (Object) null, 0);
        lambda$Fn8 = new ModuleMethod(frame2, 26, (Object) null, 0);
        lambda$Fn9 = new ModuleMethod(frame2, 27, (Object) null, 0);
        lambda$Fn10 = new ModuleMethod(frame2, 28, (Object) null, 0);
        lambda$Fn11 = new ModuleMethod(frame2, 29, (Object) null, 0);
        lambda$Fn12 = new ModuleMethod(frame2, 30, (Object) null, 0);
        lambda$Fn13 = new ModuleMethod(frame2, 31, (Object) null, 0);
        lambda$Fn14 = new ModuleMethod(frame2, 32, (Object) null, 0);
        lambda$Fn15 = new ModuleMethod(frame2, 33, (Object) null, 0);
        lambda$Fn16 = new ModuleMethod(frame2, 34, (Object) null, 0);
        lambda$Fn17 = new ModuleMethod(frame2, 35, (Object) null, 0);
        lambda$Fn18 = new ModuleMethod(frame2, 36, (Object) null, 0);
        lambda$Fn19 = new ModuleMethod(frame2, 37, (Object) null, 0);
        lambda$Fn20 = new ModuleMethod(frame2, 38, (Object) null, 0);
        lambda$Fn21 = new ModuleMethod(frame2, 39, (Object) null, 0);
        lambda$Fn22 = new ModuleMethod(frame2, 40, (Object) null, 0);
        lambda$Fn23 = new ModuleMethod(frame2, 41, (Object) null, 0);
        this.Button3$Click = new ModuleMethod(frame2, 42, Lit83, 0);
        lambda$Fn24 = new ModuleMethod(frame2, 43, (Object) null, 0);
        lambda$Fn25 = new ModuleMethod(frame2, 44, (Object) null, 0);
        this.Button4$Click = new ModuleMethod(frame2, 45, Lit90, 0);
        lambda$Fn26 = new ModuleMethod(frame2, 46, (Object) null, 0);
        lambda$Fn27 = new ModuleMethod(frame2, 47, (Object) null, 0);
        this.Button5$Click = new ModuleMethod(frame2, 48, Lit96, 0);
        lambda$Fn28 = new ModuleMethod(frame2, 49, (Object) null, 0);
        lambda$Fn29 = new ModuleMethod(frame2, 50, (Object) null, 0);
        this.Button6$Click = new ModuleMethod(frame2, 51, Lit101, 0);
        lambda$Fn30 = new ModuleMethod(frame2, 52, (Object) null, 0);
        lambda$Fn31 = new ModuleMethod(frame2, 53, (Object) null, 0);
        lambda$Fn32 = new ModuleMethod(frame2, 54, (Object) null, 0);
        lambda$Fn33 = new ModuleMethod(frame2, 55, (Object) null, 0);
        this.Button7$Click = new ModuleMethod(frame2, 56, Lit113, 0);
        lambda$Fn34 = new ModuleMethod(frame2, 57, (Object) null, 0);
        lambda$Fn35 = new ModuleMethod(frame2, 58, (Object) null, 0);
        this.Button8$Click = new ModuleMethod(frame2, 59, Lit118, 0);
        lambda$Fn36 = new ModuleMethod(frame2, 60, (Object) null, 0);
        lambda$Fn37 = new ModuleMethod(frame2, 61, (Object) null, 0);
        this.Button9$Click = new ModuleMethod(frame2, 62, Lit123, 0);
        lambda$Fn38 = new ModuleMethod(frame2, 63, (Object) null, 0);
        lambda$Fn39 = new ModuleMethod(frame2, 64, (Object) null, 0);
        this.Button10$Click = new ModuleMethod(frame2, 65, Lit129, 0);
        lambda$Fn40 = new ModuleMethod(frame2, 66, (Object) null, 0);
        lambda$Fn41 = new ModuleMethod(frame2, 67, (Object) null, 0);
        this.Button43$Click = new ModuleMethod(frame2, 68, Lit142, 0);
    }

    public Object lookupInFormEnvironment(Symbol symbol) {
        return lookupInFormEnvironment(symbol, Boolean.FALSE);
    }

    public void run() {
        CallContext instance = CallContext.getInstance();
        Consumer consumer = instance.consumer;
        instance.consumer = VoidConsumer.instance;
        try {
            run(instance);
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        ModuleBody.runCleanup(instance, th, consumer);
    }

    public final void run(CallContext $ctx) {
        Consumer $result = $ctx.consumer;
        runtime.$instance.run();
        this.$Stdebug$Mnform$St = Boolean.FALSE;
        SimpleSymbol simpleSymbol = Lit0;
        this.form$Mnenvironment = Environment.make(misc.symbol$To$String(simpleSymbol));
        FString stringAppend = strings.stringAppend(misc.symbol$To$String(simpleSymbol), "-global-vars");
        this.global$Mnvar$Mnenvironment = Environment.make(stringAppend == null ? null : stringAppend.toString());
        Screen2 = null;
        this.form$Mnname$Mnsymbol = simpleSymbol;
        this.events$Mnto$Mnregister = LList.Empty;
        this.components$Mnto$Mncreate = LList.Empty;
        this.global$Mnvars$Mnto$Mncreate = LList.Empty;
        this.form$Mndo$Mnafter$Mncreation = LList.Empty;
        runtime.$instance.run();
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit3, Lit4), $result);
        } else {
            addToGlobalVars(Lit3, lambda$Fn2);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            SimpleSymbol simpleSymbol2 = Lit5;
            SimpleSymbol simpleSymbol3 = Lit6;
            runtime.setAndCoerceProperty$Ex(simpleSymbol, simpleSymbol2, "hd", simpleSymbol3);
            runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit7, "portrait", simpleSymbol3);
            runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit8, Boolean.TRUE, Lit9);
            runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit10, "Responsive", simpleSymbol3);
            runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit11, "Classic", simpleSymbol3);
            Values.writeValues(runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit12, "Survey", simpleSymbol3), $result);
        } else {
            addToFormDoAfterCreation(new Promise(lambda$Fn3));
        }
        this.VerticalArrangement1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(simpleSymbol, Lit13, Lit14, lambda$Fn4), $result);
        } else {
            addToComponents(simpleSymbol, Lit22, Lit14, lambda$Fn5);
        }
        this.HorizontalArrangement1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit14, Lit23, Lit24, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit14, Lit25, Lit24, Boolean.FALSE);
        }
        this.Label1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit24, Lit26, Lit27, lambda$Fn6), $result);
        } else {
            addToComponents(Lit24, Lit29, Lit27, lambda$Fn7);
        }
        this.TextBox1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit24, Lit30, Lit31, lambda$Fn8), $result);
        } else {
            addToComponents(Lit24, Lit33, Lit31, lambda$Fn9);
        }
        this.HorizontalArrangement3 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit14, Lit34, Lit35, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit14, Lit36, Lit35, Boolean.FALSE);
        }
        this.HorizontalArrangement2 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit35, Lit37, Lit38, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit35, Lit39, Lit38, Boolean.FALSE);
        }
        this.Label2 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit38, Lit40, Lit41, lambda$Fn10), $result);
        } else {
            addToComponents(Lit38, Lit42, Lit41, lambda$Fn11);
        }
        this.Button1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit38, Lit43, Lit44, lambda$Fn12), $result);
        } else {
            addToComponents(Lit38, Lit45, Lit44, lambda$Fn13);
        }
        this.Button2 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit38, Lit46, Lit47, lambda$Fn14), $result);
        } else {
            addToComponents(Lit38, Lit48, Lit47, lambda$Fn15);
        }
        this.Image1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit14, Lit49, Lit50, lambda$Fn16), $result);
        } else {
            addToComponents(Lit14, Lit54, Lit50, lambda$Fn17);
        }
        this.Label6 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit14, Lit55, Lit56, lambda$Fn18), $result);
        } else {
            addToComponents(Lit14, Lit63, Lit56, lambda$Fn19);
        }
        this.Label18 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit14, Lit64, Lit65, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit14, Lit66, Lit65, Boolean.FALSE);
        }
        this.HorizontalArrangement4 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit14, Lit67, Lit68, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit14, Lit69, Lit68, Boolean.FALSE);
        }
        this.Label4 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit68, Lit70, Lit71, lambda$Fn20), $result);
        } else {
            addToComponents(Lit68, Lit73, Lit71, lambda$Fn21);
        }
        this.HorizontalArrangement5 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit14, Lit74, Lit75, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit14, Lit76, Lit75, Boolean.FALSE);
        }
        this.Button3 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit75, Lit77, Lit78, lambda$Fn22), $result);
        } else {
            addToComponents(Lit75, Lit80, Lit78, lambda$Fn23);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit83, this.Button3$Click);
        } else {
            addToFormEnvironment(Lit83, this.Button3$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button3", "Click");
        } else {
            addToEvents(Lit78, Lit84);
        }
        this.Button4 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit75, Lit85, Lit86, lambda$Fn24), $result);
        } else {
            addToComponents(Lit75, Lit87, Lit86, lambda$Fn25);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit90, this.Button4$Click);
        } else {
            addToFormEnvironment(Lit90, this.Button4$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button4", "Click");
        } else {
            addToEvents(Lit86, Lit84);
        }
        this.Button5 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit75, Lit91, Lit92, lambda$Fn26), $result);
        } else {
            addToComponents(Lit75, Lit93, Lit92, lambda$Fn27);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit96, this.Button5$Click);
        } else {
            addToFormEnvironment(Lit96, this.Button5$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button5", "Click");
        } else {
            addToEvents(Lit92, Lit84);
        }
        this.Button6 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit75, Lit97, Lit98, lambda$Fn28), $result);
        } else {
            addToComponents(Lit75, Lit99, Lit98, lambda$Fn29);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit101, this.Button6$Click);
        } else {
            addToFormEnvironment(Lit101, this.Button6$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button6", "Click");
        } else {
            addToEvents(Lit98, Lit84);
        }
        this.Label19 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit14, Lit102, Lit103, lambda$Fn30), $result);
        } else {
            addToComponents(Lit14, Lit105, Lit103, lambda$Fn31);
        }
        this.HorizontalArrangement6 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit14, Lit106, Lit107, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit14, Lit108, Lit107, Boolean.FALSE);
        }
        this.Button7 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit107, Lit109, Lit110, lambda$Fn32), $result);
        } else {
            addToComponents(Lit107, Lit111, Lit110, lambda$Fn33);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit113, this.Button7$Click);
        } else {
            addToFormEnvironment(Lit113, this.Button7$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button7", "Click");
        } else {
            addToEvents(Lit110, Lit84);
        }
        this.Button8 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit107, Lit114, Lit115, lambda$Fn34), $result);
        } else {
            addToComponents(Lit107, Lit116, Lit115, lambda$Fn35);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit118, this.Button8$Click);
        } else {
            addToFormEnvironment(Lit118, this.Button8$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button8", "Click");
        } else {
            addToEvents(Lit115, Lit84);
        }
        this.Button9 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit107, Lit119, Lit120, lambda$Fn36), $result);
        } else {
            addToComponents(Lit107, Lit121, Lit120, lambda$Fn37);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit123, this.Button9$Click);
        } else {
            addToFormEnvironment(Lit123, this.Button9$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button9", "Click");
        } else {
            addToEvents(Lit120, Lit84);
        }
        this.Button10 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit107, Lit124, Lit125, lambda$Fn38), $result);
        } else {
            addToComponents(Lit107, Lit126, Lit125, lambda$Fn39);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit129, this.Button10$Click);
        } else {
            addToFormEnvironment(Lit129, this.Button10$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button10", "Click");
        } else {
            addToEvents(Lit125, Lit84);
        }
        this.Label20 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit14, Lit130, Lit128, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit14, Lit131, Lit128, Boolean.FALSE);
        }
        this.Button43 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit14, Lit132, Lit133, lambda$Fn40), $result);
        } else {
            addToComponents(Lit14, Lit137, Lit133, lambda$Fn41);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit142, this.Button43$Click);
        } else {
            addToFormEnvironment(Lit142, this.Button43$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button43", "Click");
        } else {
            addToEvents(Lit133, Lit84);
        }
        this.TinyDB1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(simpleSymbol, Lit143, Lit138, Boolean.FALSE), $result);
        } else {
            addToComponents(simpleSymbol, Lit144, Lit138, Boolean.FALSE);
        }
        runtime.initRuntime();
    }

    static IntNum lambda3() {
        return Lit4;
    }

    static Object lambda4() {
        SimpleSymbol simpleSymbol = Lit0;
        SimpleSymbol simpleSymbol2 = Lit5;
        SimpleSymbol simpleSymbol3 = Lit6;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, simpleSymbol2, "hd", simpleSymbol3);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit7, "portrait", simpleSymbol3);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit8, Boolean.TRUE, Lit9);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit10, "Responsive", simpleSymbol3);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit11, "Classic", simpleSymbol3);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit12, "Survey", simpleSymbol3);
    }

    static Object lambda5() {
        SimpleSymbol simpleSymbol = Lit14;
        SimpleSymbol simpleSymbol2 = Lit15;
        IntNum intNum = Lit16;
        SimpleSymbol simpleSymbol3 = Lit17;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, simpleSymbol2, intNum, simpleSymbol3);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit18, Lit19, simpleSymbol3);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit20, Lit21, simpleSymbol3);
    }

    static Object lambda6() {
        SimpleSymbol simpleSymbol = Lit14;
        SimpleSymbol simpleSymbol2 = Lit15;
        IntNum intNum = Lit16;
        SimpleSymbol simpleSymbol3 = Lit17;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, simpleSymbol2, intNum, simpleSymbol3);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit18, Lit19, simpleSymbol3);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit20, Lit21, simpleSymbol3);
    }

    static Object lambda7() {
        return runtime.setAndCoerceProperty$Ex(Lit27, Lit28, "Age", Lit6);
    }

    static Object lambda8() {
        return runtime.setAndCoerceProperty$Ex(Lit27, Lit28, "Age", Lit6);
    }

    static Object lambda10() {
        return runtime.setAndCoerceProperty$Ex(Lit31, Lit32, Boolean.TRUE, Lit9);
    }

    static Object lambda9() {
        return runtime.setAndCoerceProperty$Ex(Lit31, Lit32, Boolean.TRUE, Lit9);
    }

    static Object lambda11() {
        return runtime.setAndCoerceProperty$Ex(Lit41, Lit28, "Gender", Lit6);
    }

    static Object lambda12() {
        return runtime.setAndCoerceProperty$Ex(Lit41, Lit28, "Gender", Lit6);
    }

    static Object lambda13() {
        return runtime.setAndCoerceProperty$Ex(Lit44, Lit28, "Male", Lit6);
    }

    static Object lambda14() {
        return runtime.setAndCoerceProperty$Ex(Lit44, Lit28, "Male", Lit6);
    }

    static Object lambda15() {
        return runtime.setAndCoerceProperty$Ex(Lit47, Lit28, "Female", Lit6);
    }

    static Object lambda16() {
        return runtime.setAndCoerceProperty$Ex(Lit47, Lit28, "Female", Lit6);
    }

    static Object lambda17() {
        SimpleSymbol simpleSymbol = Lit50;
        SimpleSymbol simpleSymbol2 = Lit18;
        IntNum intNum = Lit51;
        SimpleSymbol simpleSymbol3 = Lit17;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, simpleSymbol2, intNum, simpleSymbol3);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit52, "ne.png", Lit6);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit20, Lit53, simpleSymbol3);
    }

    static Object lambda18() {
        SimpleSymbol simpleSymbol = Lit50;
        SimpleSymbol simpleSymbol2 = Lit18;
        IntNum intNum = Lit51;
        SimpleSymbol simpleSymbol3 = Lit17;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, simpleSymbol2, intNum, simpleSymbol3);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit52, "ne.png", Lit6);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit20, Lit53, simpleSymbol3);
    }

    static Object lambda19() {
        SimpleSymbol simpleSymbol = Lit56;
        SimpleSymbol simpleSymbol2 = Lit15;
        IntNum intNum = Lit57;
        SimpleSymbol simpleSymbol3 = Lit17;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, simpleSymbol2, intNum, simpleSymbol3);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit58, Boolean.TRUE, Lit9);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit59, Lit60, simpleSymbol3);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit28, "Please answer these 12 simple questions ", Lit6);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit61, Lit62, simpleSymbol3);
    }

    static Object lambda20() {
        SimpleSymbol simpleSymbol = Lit56;
        SimpleSymbol simpleSymbol2 = Lit15;
        IntNum intNum = Lit57;
        SimpleSymbol simpleSymbol3 = Lit17;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, simpleSymbol2, intNum, simpleSymbol3);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit58, Boolean.TRUE, Lit9);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit59, Lit60, simpleSymbol3);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit28, "Please answer these 12 simple questions ", Lit6);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit61, Lit62, simpleSymbol3);
    }

    static Object lambda21() {
        SimpleSymbol simpleSymbol = Lit71;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit15, Lit72, Lit17);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit28, "Have you noticed pain or discomfort in your arms, neck, jaw, shoulder or back?", Lit6);
    }

    static Object lambda22() {
        SimpleSymbol simpleSymbol = Lit71;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit15, Lit72, Lit17);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit28, "Have you noticed pain or discomfort in your arms, neck, jaw, shoulder or back?", Lit6);
    }

    static Object lambda23() {
        SimpleSymbol simpleSymbol = Lit78;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit18, Lit79, Lit17);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit28, "Yes", Lit6);
    }

    static Object lambda24() {
        SimpleSymbol simpleSymbol = Lit78;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit18, Lit79, Lit17);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit28, "Yes", Lit6);
    }

    public Object Button3$Click() {
        runtime.setThisForm();
        return runtime.addGlobalVarToCurrentFormEnvironment(Lit3, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(Lit4, Lit81), Lit82, "+"));
    }

    static Object lambda25() {
        return runtime.setAndCoerceProperty$Ex(Lit86, Lit28, "Sometimes", Lit6);
    }

    static Object lambda26() {
        return runtime.setAndCoerceProperty$Ex(Lit86, Lit28, "Sometimes", Lit6);
    }

    public Object Button4$Click() {
        runtime.setThisForm();
        return runtime.addGlobalVarToCurrentFormEnvironment(Lit3, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(Lit4, Lit88), Lit89, "+"));
    }

    static Object lambda27() {
        return runtime.setAndCoerceProperty$Ex(Lit92, Lit28, "Rarely", Lit6);
    }

    static Object lambda28() {
        return runtime.setAndCoerceProperty$Ex(Lit92, Lit28, "Rarely", Lit6);
    }

    public Object Button5$Click() {
        runtime.setThisForm();
        return runtime.addGlobalVarToCurrentFormEnvironment(Lit3, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(Lit4, Lit94), Lit95, "+"));
    }

    static Object lambda29() {
        return runtime.setAndCoerceProperty$Ex(Lit98, Lit28, "No", Lit6);
    }

    static Object lambda30() {
        return runtime.setAndCoerceProperty$Ex(Lit98, Lit28, "No", Lit6);
    }

    public Object Button6$Click() {
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit3;
        AddOp addOp = AddOp.$Pl;
        IntNum intNum = Lit4;
        return runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(addOp, LList.list2(intNum, intNum), Lit100, "+"));
    }

    static Object lambda31() {
        SimpleSymbol simpleSymbol = Lit103;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit15, Lit104, Lit17);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit28, "Do you feel stressed out very often?", Lit6);
    }

    static Object lambda32() {
        SimpleSymbol simpleSymbol = Lit103;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit15, Lit104, Lit17);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit28, "Do you feel stressed out very often?", Lit6);
    }

    static Object lambda33() {
        return runtime.setAndCoerceProperty$Ex(Lit110, Lit28, "Yes", Lit6);
    }

    static Object lambda34() {
        return runtime.setAndCoerceProperty$Ex(Lit110, Lit28, "Yes", Lit6);
    }

    public Object Button7$Click() {
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit3;
        return runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit81), Lit112, "+"));
    }

    static Object lambda35() {
        return runtime.setAndCoerceProperty$Ex(Lit115, Lit28, "Sometimes", Lit6);
    }

    static Object lambda36() {
        return runtime.setAndCoerceProperty$Ex(Lit115, Lit28, "Sometimes", Lit6);
    }

    public Object Button8$Click() {
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit3;
        return runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit88), Lit117, "+"));
    }

    static Object lambda37() {
        return runtime.setAndCoerceProperty$Ex(Lit120, Lit28, "Rarely", Lit6);
    }

    static Object lambda38() {
        return runtime.setAndCoerceProperty$Ex(Lit120, Lit28, "Rarely", Lit6);
    }

    public Object Button9$Click() {
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit3;
        return runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit94), Lit122, "+"));
    }

    static Object lambda39() {
        return runtime.setAndCoerceProperty$Ex(Lit125, Lit28, "No", Lit6);
    }

    static Object lambda40() {
        return runtime.setAndCoerceProperty$Ex(Lit125, Lit28, "No", Lit6);
    }

    public Object Button10$Click() {
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit3;
        runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit4), Lit127, "+"));
        return runtime.setAndCoerceProperty$Ex(Lit128, Lit28, runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit6);
    }

    static Object lambda41() {
        SimpleSymbol simpleSymbol = Lit133;
        SimpleSymbol simpleSymbol2 = Lit15;
        IntNum intNum = Lit134;
        SimpleSymbol simpleSymbol3 = Lit17;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, simpleSymbol2, intNum, simpleSymbol3);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit135, Lit81, simpleSymbol3);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit28, "Next", Lit6);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit61, Lit136, simpleSymbol3);
    }

    static Object lambda42() {
        SimpleSymbol simpleSymbol = Lit133;
        SimpleSymbol simpleSymbol2 = Lit15;
        IntNum intNum = Lit134;
        SimpleSymbol simpleSymbol3 = Lit17;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, simpleSymbol2, intNum, simpleSymbol3);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit135, Lit81, simpleSymbol3);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit28, "Next", Lit6);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit61, Lit136, simpleSymbol3);
    }

    public Object Button43$Click() {
        runtime.setThisForm();
        runtime.callComponentMethod(Lit138, Lit139, LList.list2("value", runtime.lookupGlobalVarInCurrentFormEnvironment(Lit3, runtime.$Stthe$Mnnull$Mnvalue$St)), Lit140);
        return runtime.callYailPrimitive(runtime.open$Mnanother$Mnscreen, LList.list1("Screen5"), Lit141, "open another screen");
    }

    /* compiled from: Screen2.yail */
    public class frame extends ModuleBody {
        Screen2 $main;

        public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
            switch (moduleMethod.selector) {
                case 1:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 2:
                    if (!(obj instanceof Screen2)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 3:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 5:
                    if (!(obj instanceof Symbol)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 7:
                    if (!(obj instanceof Symbol)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 12:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 13:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 14:
                    if (!(obj instanceof Screen2)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                default:
                    return super.match1(moduleMethod, obj, callContext);
            }
        }

        public int match2(ModuleMethod moduleMethod, Object obj, Object obj2, CallContext callContext) {
            switch (moduleMethod.selector) {
                case 4:
                    if (!(obj instanceof Symbol)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 5:
                    if (!(obj instanceof Symbol)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 8:
                    if (!(obj instanceof Symbol)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 9:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 11:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                case 17:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.proc = moduleMethod;
                    callContext.pc = 2;
                    return 0;
                default:
                    return super.match2(moduleMethod, obj, obj2, callContext);
            }
        }

        public int match4(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, Object obj4, CallContext callContext) {
            switch (moduleMethod.selector) {
                case 10:
                    callContext.value1 = obj;
                    callContext.value2 = obj2;
                    callContext.value3 = obj3;
                    callContext.value4 = obj4;
                    callContext.proc = moduleMethod;
                    callContext.pc = 4;
                    return 0;
                case 15:
                    if (!(obj instanceof Screen2)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    if (!(obj2 instanceof Component)) {
                        return -786430;
                    }
                    callContext.value2 = obj2;
                    if (!(obj3 instanceof String)) {
                        return -786429;
                    }
                    callContext.value3 = obj3;
                    if (!(obj4 instanceof String)) {
                        return -786428;
                    }
                    callContext.value4 = obj4;
                    callContext.proc = moduleMethod;
                    callContext.pc = 4;
                    return 0;
                case 16:
                    if (!(obj instanceof Screen2)) {
                        return -786431;
                    }
                    callContext.value1 = obj;
                    if (!(obj2 instanceof Component)) {
                        return -786430;
                    }
                    callContext.value2 = obj2;
                    if (!(obj3 instanceof String)) {
                        return -786429;
                    }
                    callContext.value3 = obj3;
                    callContext.value4 = obj4;
                    callContext.proc = moduleMethod;
                    callContext.pc = 4;
                    return 0;
                default:
                    return super.match4(moduleMethod, obj, obj2, obj3, obj4, callContext);
            }
        }

        public Object apply1(ModuleMethod moduleMethod, Object obj) {
            switch (moduleMethod.selector) {
                case 1:
                    return this.$main.getSimpleName(obj);
                case 2:
                    try {
                        this.$main.onCreate((Bundle) obj);
                        return Values.empty;
                    } catch (ClassCastException e) {
                        throw new WrongType(e, "onCreate", 1, obj);
                    }
                case 3:
                    this.$main.androidLogForm(obj);
                    return Values.empty;
                case 5:
                    try {
                        return this.$main.lookupInFormEnvironment((Symbol) obj);
                    } catch (ClassCastException e2) {
                        throw new WrongType(e2, "lookup-in-form-environment", 1, obj);
                    }
                case 7:
                    try {
                        return this.$main.isBoundInFormEnvironment((Symbol) obj) ? Boolean.TRUE : Boolean.FALSE;
                    } catch (ClassCastException e3) {
                        throw new WrongType(e3, "is-bound-in-form-environment", 1, obj);
                    }
                case 12:
                    this.$main.addToFormDoAfterCreation(obj);
                    return Values.empty;
                case 13:
                    this.$main.sendError(obj);
                    return Values.empty;
                case 14:
                    this.$main.processException(obj);
                    return Values.empty;
                default:
                    return super.apply1(moduleMethod, obj);
            }
        }

        public Object apply4(ModuleMethod moduleMethod, Object obj, Object obj2, Object obj3, Object obj4) {
            boolean z = true;
            switch (moduleMethod.selector) {
                case 10:
                    this.$main.addToComponents(obj, obj2, obj3, obj4);
                    return Values.empty;
                case 15:
                    try {
                        try {
                            try {
                                try {
                                    return this.$main.dispatchEvent((Component) obj, (String) obj2, (String) obj3, (Object[]) obj4) ? Boolean.TRUE : Boolean.FALSE;
                                } catch (ClassCastException e) {
                                    throw new WrongType(e, "dispatchEvent", 4, obj4);
                                }
                            } catch (ClassCastException e2) {
                                throw new WrongType(e2, "dispatchEvent", 3, obj3);
                            }
                        } catch (ClassCastException e3) {
                            throw new WrongType(e3, "dispatchEvent", 2, obj2);
                        }
                    } catch (ClassCastException e4) {
                        throw new WrongType(e4, "dispatchEvent", 1, obj);
                    }
                case 16:
                    Screen2 screen2 = this.$main;
                    try {
                        Component component = (Component) obj;
                        try {
                            String str = (String) obj2;
                            try {
                                if (obj3 == Boolean.FALSE) {
                                    z = false;
                                }
                                try {
                                    screen2.dispatchGenericEvent(component, str, z, (Object[]) obj4);
                                    return Values.empty;
                                } catch (ClassCastException e5) {
                                    throw new WrongType(e5, "dispatchGenericEvent", 4, obj4);
                                }
                            } catch (ClassCastException e6) {
                                throw new WrongType(e6, "dispatchGenericEvent", 3, obj3);
                            }
                        } catch (ClassCastException e7) {
                            throw new WrongType(e7, "dispatchGenericEvent", 2, obj2);
                        }
                    } catch (ClassCastException e8) {
                        throw new WrongType(e8, "dispatchGenericEvent", 1, obj);
                    }
                default:
                    return super.apply4(moduleMethod, obj, obj2, obj3, obj4);
            }
        }

        public Object apply2(ModuleMethod moduleMethod, Object obj, Object obj2) {
            switch (moduleMethod.selector) {
                case 4:
                    try {
                        this.$main.addToFormEnvironment((Symbol) obj, obj2);
                        return Values.empty;
                    } catch (ClassCastException e) {
                        throw new WrongType(e, "add-to-form-environment", 1, obj);
                    }
                case 5:
                    try {
                        return this.$main.lookupInFormEnvironment((Symbol) obj, obj2);
                    } catch (ClassCastException e2) {
                        throw new WrongType(e2, "lookup-in-form-environment", 1, obj);
                    }
                case 8:
                    try {
                        this.$main.addToGlobalVarEnvironment((Symbol) obj, obj2);
                        return Values.empty;
                    } catch (ClassCastException e3) {
                        throw new WrongType(e3, "add-to-global-var-environment", 1, obj);
                    }
                case 9:
                    this.$main.addToEvents(obj, obj2);
                    return Values.empty;
                case 11:
                    this.$main.addToGlobalVars(obj, obj2);
                    return Values.empty;
                case 17:
                    return this.$main.lookupHandler(obj, obj2);
                default:
                    return super.apply2(moduleMethod, obj, obj2);
            }
        }

        public Object apply0(ModuleMethod moduleMethod) {
            switch (moduleMethod.selector) {
                case 18:
                    return Screen2.lambda2();
                case 19:
                    this.$main.$define();
                    return Values.empty;
                case 20:
                    return Screen2.lambda3();
                case 21:
                    return Screen2.lambda4();
                case 22:
                    return Screen2.lambda5();
                case 23:
                    return Screen2.lambda6();
                case 24:
                    return Screen2.lambda7();
                case 25:
                    return Screen2.lambda8();
                case 26:
                    return Screen2.lambda9();
                case 27:
                    return Screen2.lambda10();
                case 28:
                    return Screen2.lambda11();
                case 29:
                    return Screen2.lambda12();
                case 30:
                    return Screen2.lambda13();
                case 31:
                    return Screen2.lambda14();
                case 32:
                    return Screen2.lambda15();
                case 33:
                    return Screen2.lambda16();
                case 34:
                    return Screen2.lambda17();
                case 35:
                    return Screen2.lambda18();
                case 36:
                    return Screen2.lambda19();
                case 37:
                    return Screen2.lambda20();
                case 38:
                    return Screen2.lambda21();
                case 39:
                    return Screen2.lambda22();
                case 40:
                    return Screen2.lambda23();
                case 41:
                    return Screen2.lambda24();
                case 42:
                    return this.$main.Button3$Click();
                case 43:
                    return Screen2.lambda25();
                case 44:
                    return Screen2.lambda26();
                case 45:
                    return this.$main.Button4$Click();
                case 46:
                    return Screen2.lambda27();
                case 47:
                    return Screen2.lambda28();
                case 48:
                    return this.$main.Button5$Click();
                case 49:
                    return Screen2.lambda29();
                case 50:
                    return Screen2.lambda30();
                case 51:
                    return this.$main.Button6$Click();
                case 52:
                    return Screen2.lambda31();
                case 53:
                    return Screen2.lambda32();
                case 54:
                    return Screen2.lambda33();
                case 55:
                    return Screen2.lambda34();
                case 56:
                    return this.$main.Button7$Click();
                case 57:
                    return Screen2.lambda35();
                case 58:
                    return Screen2.lambda36();
                case 59:
                    return this.$main.Button8$Click();
                case 60:
                    return Screen2.lambda37();
                case 61:
                    return Screen2.lambda38();
                case 62:
                    return this.$main.Button9$Click();
                case 63:
                    return Screen2.lambda39();
                case 64:
                    return Screen2.lambda40();
                case 65:
                    return this.$main.Button10$Click();
                case 66:
                    return Screen2.lambda41();
                case 67:
                    return Screen2.lambda42();
                case 68:
                    return this.$main.Button43$Click();
                default:
                    return super.apply0(moduleMethod);
            }
        }

        public int match0(ModuleMethod moduleMethod, CallContext callContext) {
            switch (moduleMethod.selector) {
                case 18:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 19:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                case 50:
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    callContext.proc = moduleMethod;
                    callContext.pc = 0;
                    return 0;
                default:
                    return super.match0(moduleMethod, callContext);
            }
        }
    }

    public String getSimpleName(Object object) {
        return object.getClass().getSimpleName();
    }

    public void onCreate(Bundle icicle) {
        AppInventorCompatActivity.setClassicModeFromYail(true);
        super.onCreate(icicle);
    }

    public void androidLogForm(Object message) {
    }

    public void addToFormEnvironment(Symbol name, Object object) {
        androidLogForm(Format.formatToString(0, "Adding ~A to env ~A with value ~A", name, this.form$Mnenvironment, object));
        this.form$Mnenvironment.put(name, object);
    }

    public Object lookupInFormEnvironment(Symbol name, Object default$Mnvalue) {
        Environment environment = this.form$Mnenvironment;
        boolean x = true & ((environment == null ? 1 : 0) + 1);
        if (!x ? !x : !environment.isBound(name)) {
            return default$Mnvalue;
        }
        return this.form$Mnenvironment.get(name);
    }

    public boolean isBoundInFormEnvironment(Symbol name) {
        return this.form$Mnenvironment.isBound(name);
    }

    public void addToGlobalVarEnvironment(Symbol name, Object object) {
        androidLogForm(Format.formatToString(0, "Adding ~A to env ~A with value ~A", name, this.global$Mnvar$Mnenvironment, object));
        this.global$Mnvar$Mnenvironment.put(name, object);
    }

    public void addToEvents(Object component$Mnname, Object event$Mnname) {
        this.events$Mnto$Mnregister = lists.cons(lists.cons(component$Mnname, event$Mnname), this.events$Mnto$Mnregister);
    }

    public void addToComponents(Object container$Mnname, Object component$Mntype, Object component$Mnname, Object init$Mnthunk) {
        this.components$Mnto$Mncreate = lists.cons(LList.list4(container$Mnname, component$Mntype, component$Mnname, init$Mnthunk), this.components$Mnto$Mncreate);
    }

    public void addToGlobalVars(Object var, Object val$Mnthunk) {
        this.global$Mnvars$Mnto$Mncreate = lists.cons(LList.list2(var, val$Mnthunk), this.global$Mnvars$Mnto$Mncreate);
    }

    public void addToFormDoAfterCreation(Object thunk) {
        this.form$Mndo$Mnafter$Mncreation = lists.cons(thunk, this.form$Mndo$Mnafter$Mncreation);
    }

    public void sendError(Object error) {
        RetValManager.sendError(error == null ? null : error.toString());
    }

    public void processException(Object ex) {
        Object apply1 = Scheme.applyToArgs.apply1(GetNamedPart.getNamedPart.apply2(ex, Lit1));
        RuntimeErrorAlert.alert(this, apply1 == null ? null : apply1.toString(), ex instanceof YailRuntimeError ? ((YailRuntimeError) ex).getErrorType() : "Runtime Error", "End Application");
    }

    public boolean dispatchEvent(Component componentObject, String registeredComponentName, String eventName, Object[] args) {
        SimpleSymbol registeredObject = misc.string$To$Symbol(registeredComponentName);
        if (!isBoundInFormEnvironment(registeredObject)) {
            EventDispatcher.unregisterEventForDelegation(this, registeredComponentName, eventName);
            return false;
        } else if (lookupInFormEnvironment(registeredObject) != componentObject) {
            return false;
        } else {
            boolean x = true;
            try {
                Scheme.apply.apply2(lookupHandler(registeredComponentName, eventName), LList.makeList(args, 0));
                return true;
            } catch (StopBlocksExecution e) {
                StopBlocksExecution exception = e;
                return false;
            } catch (PermissionException e2) {
                PermissionException exception2 = e2;
                exception2.printStackTrace();
                if (this != componentObject) {
                    x = false;
                }
                if (!x ? !x : !IsEqual.apply(eventName, "PermissionNeeded")) {
                    PermissionDenied(componentObject, eventName, exception2.getPermissionNeeded());
                    return false;
                }
                processException(exception2);
                return false;
            } catch (Throwable th) {
                Throwable exception3 = th;
                androidLogForm(exception3.getMessage());
                exception3.printStackTrace();
                processException(exception3);
                return false;
            }
        }
    }

    public void dispatchGenericEvent(Component componentObject, String eventName, boolean notAlreadyHandled, Object[] args) {
        boolean x = false;
        Object handler = lookupInFormEnvironment(misc.string$To$Symbol(strings.stringAppend("any$", getSimpleName(componentObject), "$", eventName)));
        if (handler != Boolean.FALSE) {
            try {
                Scheme.apply.apply2(handler, lists.cons(componentObject, lists.cons(notAlreadyHandled ? Boolean.TRUE : Boolean.FALSE, LList.makeList(args, 0))));
            } catch (StopBlocksExecution e) {
                StopBlocksExecution exception = e;
            } catch (PermissionException e2) {
                PermissionException exception2 = e2;
                exception2.printStackTrace();
                if (this == componentObject) {
                    x = true;
                }
                if (!x ? !x : !IsEqual.apply(eventName, "PermissionNeeded")) {
                    PermissionDenied(componentObject, eventName, exception2.getPermissionNeeded());
                } else {
                    processException(exception2);
                }
            } catch (Throwable th) {
                Throwable exception3 = th;
                androidLogForm(exception3.getMessage());
                exception3.printStackTrace();
                processException(exception3);
            }
        }
    }

    public Object lookupHandler(Object componentName, Object eventName) {
        String str = null;
        String obj = componentName == null ? null : componentName.toString();
        if (eventName != null) {
            str = eventName.toString();
        }
        return lookupInFormEnvironment(misc.string$To$Symbol(EventDispatcher.makeFullEventName(obj, str)));
    }

    public void $define() {
        int i;
        Object arg0;
        Object arg02;
        Object arg03;
        WrongType wrongType;
        Object var;
        Object apply1;
        Object component$Mnname;
        Language.setDefaults(Scheme.getInstance());
        try {
            run();
        } catch (Exception exception) {
            Exception exception2 = exception;
            androidLogForm(exception2.getMessage());
            processException(exception2);
        }
        Screen2 = this;
        addToFormEnvironment(Lit0, this);
        Object obj = this.events$Mnto$Mnregister;
        Object components = obj;
        Object arg04 = obj;
        while (true) {
            i = -2;
            if (arg04 == LList.Empty) {
                try {
                    break;
                } catch (ClassCastException e) {
                    throw new WrongType(e, "arg0", -2, arg0);
                } catch (ClassCastException e2) {
                    throw new WrongType(e2, "arg0", -2, arg02);
                } catch (ClassCastException e3) {
                    throw new WrongType(e3, "lookup-in-form-environment", 0, apply1);
                } catch (ClassCastException e4) {
                    throw new WrongType(e4, "add-to-form-environment", 0, component$Mnname);
                } catch (ClassCastException e5) {
                    throw new WrongType(e5, "arg0", i, arg03);
                } catch (ClassCastException e6) {
                    throw new WrongType(e6, "add-to-global-var-environment", 0, var);
                } catch (YailRuntimeError exception3) {
                    Object obj2 = components;
                    processException(exception3);
                    return;
                }
            } else {
                try {
                    Pair arg05 = (Pair) arg04;
                    Object event$Mninfo = arg05.getCar();
                    Object apply12 = lists.car.apply1(event$Mninfo);
                    String obj3 = apply12 == null ? null : apply12.toString();
                    Object apply13 = lists.cdr.apply1(event$Mninfo);
                    EventDispatcher.registerEventForDelegation(this, obj3, apply13 == null ? null : apply13.toString());
                    arg04 = arg05.getCdr();
                } catch (ClassCastException e7) {
                    throw new WrongType(e7, "arg0", -2, arg04);
                }
            }
        }
        components = lists.reverse(this.components$Mnto$Mncreate);
        addToGlobalVars(Lit2, lambda$Fn1);
        arg0 = lists.reverse(this.form$Mndo$Mnafter$Mncreation);
        while (arg0 != LList.Empty) {
            Pair arg06 = (Pair) arg0;
            misc.force(arg06.getCar());
            arg0 = arg06.getCdr();
            i = -2;
        }
        Object var$Mnval = null;
        arg02 = components;
        while (arg02 != LList.Empty) {
            Pair arg07 = (Pair) arg02;
            Object component$Mninfo = arg07.getCar();
            Object apply14 = lists.caddr.apply1(component$Mninfo);
            lists.cadddr.apply1(component$Mninfo);
            Object component$Mntype = lists.cadr.apply1(component$Mninfo);
            apply1 = lists.car.apply1(component$Mninfo);
            component$Mnname = apply14;
            Object obj4 = apply1;
            Object component$Mnobject = Invoke.make.apply2(component$Mntype, lookupInFormEnvironment((Symbol) apply1));
            SlotSet.set$Mnfield$Ex.apply3(this, component$Mnname, component$Mnobject);
            addToFormEnvironment((Symbol) component$Mnname, component$Mnobject);
            arg02 = arg07.getCdr();
            Pair pair = arg07;
            var$Mnval = component$Mninfo;
            i = -2;
        }
        arg03 = lists.reverse(this.global$Mnvars$Mnto$Mncreate);
        while (arg03 != LList.Empty) {
            Pair arg08 = (Pair) arg03;
            var$Mnval = arg08.getCar();
            var = lists.car.apply1(var$Mnval);
            addToGlobalVarEnvironment((Symbol) var, Scheme.applyToArgs.apply1(lists.cadr.apply1(var$Mnval)));
            arg03 = arg08.getCdr();
            Pair pair2 = arg08;
        }
        Object component$Mndescriptors = components;
        Object arg09 = component$Mndescriptors;
        while (arg09 != LList.Empty) {
            try {
                Pair arg010 = (Pair) arg09;
                Object component$Mninfo2 = arg010.getCar();
                lists.caddr.apply1(component$Mninfo2);
                Object obj5 = var$Mnval;
                var$Mnval = lists.cadddr.apply1(component$Mninfo2);
                if (var$Mnval != Boolean.FALSE) {
                    Scheme.applyToArgs.apply1(var$Mnval);
                }
                arg09 = arg010.getCdr();
            } catch (ClassCastException e8) {
                wrongType = new WrongType(e8, "arg0", i, arg09);
                throw wrongType;
            }
        }
        Object arg011 = component$Mndescriptors;
        while (arg011 != LList.Empty) {
            try {
                Pair arg012 = (Pair) arg011;
                Object component$Mninfo3 = arg012.getCar();
                Object apply15 = lists.caddr.apply1(component$Mninfo3);
                lists.cadddr.apply1(component$Mninfo3);
                Object obj6 = var$Mnval;
                var$Mnval = apply15;
                callInitialize(SlotGet.field.apply2(this, var$Mnval));
                arg011 = arg012.getCdr();
            } catch (ClassCastException e9) {
                wrongType = new WrongType(e9, "arg0", i, arg011);
                throw wrongType;
            }
        }
        Object obj7 = components;
    }

    public static SimpleSymbol lambda1symbolAppend$V(Object[] argsArray) {
        Object symbols = LList.makeList(argsArray, 0);
        Apply apply = Scheme.apply;
        ModuleMethod moduleMethod = strings.string$Mnappend;
        Object result = LList.Empty;
        Object arg0 = symbols;
        while (arg0 != LList.Empty) {
            try {
                Pair arg02 = (Pair) arg0;
                Object cdr = arg02.getCdr();
                Object car = arg02.getCar();
                try {
                    result = Pair.make(misc.symbol$To$String((Symbol) car), result);
                    arg0 = cdr;
                } catch (ClassCastException e) {
                    throw new WrongType(e, "symbol->string", 1, car);
                }
            } catch (ClassCastException e2) {
                throw new WrongType(e2, "arg0", -2, arg0);
            }
        }
        Object apply2 = apply.apply2(moduleMethod, LList.reverseInPlace(result));
        try {
            return misc.string$To$Symbol((CharSequence) apply2);
        } catch (ClassCastException e3) {
            throw new WrongType(e3, "string->symbol", 1, apply2);
        }
    }

    static Object lambda2() {
        return null;
    }
}
