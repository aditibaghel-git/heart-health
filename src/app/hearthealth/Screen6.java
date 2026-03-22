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
import com.google.appinventor.components.runtime.Label;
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

/* compiled from: Screen6.yail */
public class Screen6 extends Form implements Runnable {
    static final SimpleSymbol Lit0 = ((SimpleSymbol) new SimpleSymbol("Screen6").readResolve());
    static final SimpleSymbol Lit1 = ((SimpleSymbol) new SimpleSymbol("getMessage").readResolve());
    static final SimpleSymbol Lit10 = ((SimpleSymbol) new SimpleSymbol("ScreenOrientation").readResolve());
    static final SimpleSymbol Lit100 = ((SimpleSymbol) new SimpleSymbol("Button32$Click").readResolve());
    static final FString Lit101 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit102 = ((SimpleSymbol) new SimpleSymbol("Button33").readResolve());
    static final FString Lit103 = new FString("com.google.appinventor.components.runtime.Button");
    static final PairWithPosition Lit104;
    static final SimpleSymbol Lit105 = ((SimpleSymbol) new SimpleSymbol("Button33$Click").readResolve());
    static final FString Lit106 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final SimpleSymbol Lit107 = ((SimpleSymbol) new SimpleSymbol("HorizontalArrangement22").readResolve());
    static final FString Lit108 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final FString Lit109 = new FString("com.google.appinventor.components.runtime.Label");
    static final SimpleSymbol Lit11 = ((SimpleSymbol) new SimpleSymbol("ShowListsAsJson").readResolve());
    static final SimpleSymbol Lit110 = ((SimpleSymbol) new SimpleSymbol("Label13").readResolve());
    static final IntNum Lit111;
    static final FString Lit112 = new FString("com.google.appinventor.components.runtime.Label");
    static final FString Lit113 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final SimpleSymbol Lit114 = ((SimpleSymbol) new SimpleSymbol("HorizontalArrangement23").readResolve());
    static final FString Lit115 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final FString Lit116 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit117 = ((SimpleSymbol) new SimpleSymbol("Button34").readResolve());
    static final FString Lit118 = new FString("com.google.appinventor.components.runtime.Button");
    static final PairWithPosition Lit119;
    static final SimpleSymbol Lit12 = ((SimpleSymbol) new SimpleSymbol(PropertyTypeConstants.PROPERTY_TYPE_BOOLEAN).readResolve());
    static final SimpleSymbol Lit120 = ((SimpleSymbol) new SimpleSymbol("Button34$Click").readResolve());
    static final FString Lit121 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit122 = ((SimpleSymbol) new SimpleSymbol("Button35").readResolve());
    static final FString Lit123 = new FString("com.google.appinventor.components.runtime.Button");
    static final PairWithPosition Lit124;
    static final SimpleSymbol Lit125 = ((SimpleSymbol) new SimpleSymbol("Button35$Click").readResolve());
    static final FString Lit126 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit127 = ((SimpleSymbol) new SimpleSymbol("Button36").readResolve());
    static final FString Lit128 = new FString("com.google.appinventor.components.runtime.Button");
    static final PairWithPosition Lit129;
    static final SimpleSymbol Lit13 = ((SimpleSymbol) new SimpleSymbol("Sizing").readResolve());
    static final SimpleSymbol Lit130 = ((SimpleSymbol) new SimpleSymbol("Button36$Click").readResolve());
    static final FString Lit131 = new FString("com.google.appinventor.components.runtime.Label");
    static final SimpleSymbol Lit132 = ((SimpleSymbol) new SimpleSymbol("Label14").readResolve());
    static final IntNum Lit133;
    static final FString Lit134 = new FString("com.google.appinventor.components.runtime.Label");
    static final FString Lit135 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final SimpleSymbol Lit136 = ((SimpleSymbol) new SimpleSymbol("HorizontalArrangement24").readResolve());
    static final FString Lit137 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final FString Lit138 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit139 = ((SimpleSymbol) new SimpleSymbol("Button37").readResolve());
    static final SimpleSymbol Lit14 = ((SimpleSymbol) new SimpleSymbol("Theme").readResolve());
    static final FString Lit140 = new FString("com.google.appinventor.components.runtime.Button");
    static final PairWithPosition Lit141;
    static final SimpleSymbol Lit142 = ((SimpleSymbol) new SimpleSymbol("Button37$Click").readResolve());
    static final FString Lit143 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit144 = ((SimpleSymbol) new SimpleSymbol("Button38").readResolve());
    static final FString Lit145 = new FString("com.google.appinventor.components.runtime.Button");
    static final PairWithPosition Lit146;
    static final SimpleSymbol Lit147 = ((SimpleSymbol) new SimpleSymbol("Button38$Click").readResolve());
    static final FString Lit148 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit149 = ((SimpleSymbol) new SimpleSymbol("Button39").readResolve());
    static final SimpleSymbol Lit15 = ((SimpleSymbol) new SimpleSymbol("Title").readResolve());
    static final FString Lit150 = new FString("com.google.appinventor.components.runtime.Button");
    static final PairWithPosition Lit151;
    static final SimpleSymbol Lit152 = ((SimpleSymbol) new SimpleSymbol("Label15").readResolve());
    static final SimpleSymbol Lit153 = ((SimpleSymbol) new SimpleSymbol("Button39$Click").readResolve());
    static final FString Lit154 = new FString("com.google.appinventor.components.runtime.Label");
    static final FString Lit155 = new FString("com.google.appinventor.components.runtime.Label");
    static final FString Lit156 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit157 = ((SimpleSymbol) new SimpleSymbol("Button40").readResolve());
    static final IntNum Lit158;
    static final SimpleSymbol Lit159 = ((SimpleSymbol) new SimpleSymbol("FontBold").readResolve());
    static final FString Lit16 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
    static final SimpleSymbol Lit160 = ((SimpleSymbol) new SimpleSymbol("Shape").readResolve());
    static final IntNum Lit161 = IntNum.make(3);
    static final SimpleSymbol Lit162 = ((SimpleSymbol) new SimpleSymbol("TextColor").readResolve());
    static final IntNum Lit163;
    static final FString Lit164 = new FString("com.google.appinventor.components.runtime.Button");
    static final IntNum Lit165 = IntNum.make(12);
    static final PairWithPosition Lit166;
    static final PairWithPosition Lit167;
    static final PairWithPosition Lit168;
    static final IntNum Lit169 = IntNum.make(24);
    static final SimpleSymbol Lit17 = ((SimpleSymbol) new SimpleSymbol("VerticalArrangement3").readResolve());
    static final PairWithPosition Lit170;
    static final PairWithPosition Lit171;
    static final PairWithPosition Lit172;
    static final SimpleSymbol Lit173 = ((SimpleSymbol) new SimpleSymbol("Button40$Click").readResolve());
    static final FString Lit174 = new FString("com.google.appinventor.components.runtime.TinyDB");
    static final FString Lit175 = new FString("com.google.appinventor.components.runtime.TinyDB");
    static final SimpleSymbol Lit176 = ((SimpleSymbol) new SimpleSymbol("get-simple-name").readResolve());
    static final SimpleSymbol Lit177 = ((SimpleSymbol) new SimpleSymbol("android-log-form").readResolve());
    static final SimpleSymbol Lit178 = ((SimpleSymbol) new SimpleSymbol("add-to-form-environment").readResolve());
    static final SimpleSymbol Lit179 = ((SimpleSymbol) new SimpleSymbol("lookup-in-form-environment").readResolve());
    static final SimpleSymbol Lit18 = ((SimpleSymbol) new SimpleSymbol("BackgroundColor").readResolve());
    static final SimpleSymbol Lit180 = ((SimpleSymbol) new SimpleSymbol("is-bound-in-form-environment").readResolve());
    static final SimpleSymbol Lit181 = ((SimpleSymbol) new SimpleSymbol("add-to-global-var-environment").readResolve());
    static final SimpleSymbol Lit182 = ((SimpleSymbol) new SimpleSymbol("add-to-events").readResolve());
    static final SimpleSymbol Lit183 = ((SimpleSymbol) new SimpleSymbol("add-to-components").readResolve());
    static final SimpleSymbol Lit184 = ((SimpleSymbol) new SimpleSymbol("add-to-global-vars").readResolve());
    static final SimpleSymbol Lit185 = ((SimpleSymbol) new SimpleSymbol("add-to-form-do-after-creation").readResolve());
    static final SimpleSymbol Lit186 = ((SimpleSymbol) new SimpleSymbol("send-error").readResolve());
    static final SimpleSymbol Lit187 = ((SimpleSymbol) new SimpleSymbol("dispatchEvent").readResolve());
    static final SimpleSymbol Lit188 = ((SimpleSymbol) new SimpleSymbol("dispatchGenericEvent").readResolve());
    static final SimpleSymbol Lit189 = ((SimpleSymbol) new SimpleSymbol("lookup-handler").readResolve());
    static final IntNum Lit19;
    static final SimpleSymbol Lit190;
    static final SimpleSymbol Lit2 = ((SimpleSymbol) new SimpleSymbol("*the-null-value*").readResolve());
    static final SimpleSymbol Lit20;
    static final SimpleSymbol Lit21 = ((SimpleSymbol) new SimpleSymbol("Height").readResolve());
    static final IntNum Lit22 = IntNum.make(-1100);
    static final SimpleSymbol Lit23 = ((SimpleSymbol) new SimpleSymbol("Width").readResolve());
    static final IntNum Lit24 = IntNum.make(-1100);
    static final FString Lit25 = new FString("com.google.appinventor.components.runtime.VerticalArrangement");
    static final FString Lit26 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final SimpleSymbol Lit27 = ((SimpleSymbol) new SimpleSymbol("HorizontalArrangement16").readResolve());
    static final FString Lit28 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final FString Lit29 = new FString("com.google.appinventor.components.runtime.Label");
    static final SimpleSymbol Lit3 = ((SimpleSymbol) new SimpleSymbol("g$value").readResolve());
    static final SimpleSymbol Lit30 = ((SimpleSymbol) new SimpleSymbol("Label10").readResolve());
    static final IntNum Lit31;
    static final SimpleSymbol Lit32 = ((SimpleSymbol) new SimpleSymbol("Text").readResolve());
    static final FString Lit33 = new FString("com.google.appinventor.components.runtime.Label");
    static final FString Lit34 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final SimpleSymbol Lit35 = ((SimpleSymbol) new SimpleSymbol("HorizontalArrangement17").readResolve());
    static final FString Lit36 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final FString Lit37 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit38 = ((SimpleSymbol) new SimpleSymbol("Button25").readResolve());
    static final FString Lit39 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit4 = ((SimpleSymbol) new SimpleSymbol(TinyDB.DEFAULT_NAMESPACE).readResolve());
    static final IntNum Lit40 = IntNum.make(2);
    static final PairWithPosition Lit41;
    static final SimpleSymbol Lit42 = ((SimpleSymbol) new SimpleSymbol("Button25$Click").readResolve());
    static final SimpleSymbol Lit43 = ((SimpleSymbol) new SimpleSymbol("Click").readResolve());
    static final FString Lit44 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit45 = ((SimpleSymbol) new SimpleSymbol("Button26").readResolve());
    static final FString Lit46 = new FString("com.google.appinventor.components.runtime.Button");
    static final IntNum Lit47 = IntNum.make(1);
    static final PairWithPosition Lit48;
    static final SimpleSymbol Lit49 = ((SimpleSymbol) new SimpleSymbol("Button26$Click").readResolve());
    static final SimpleSymbol Lit5 = ((SimpleSymbol) new SimpleSymbol("GetValue").readResolve());
    static final FString Lit50 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit51 = ((SimpleSymbol) new SimpleSymbol("Button27").readResolve());
    static final FString Lit52 = new FString("com.google.appinventor.components.runtime.Button");
    static final IntNum Lit53 = IntNum.make(0);
    static final PairWithPosition Lit54;
    static final SimpleSymbol Lit55 = ((SimpleSymbol) new SimpleSymbol("Button27$Click").readResolve());
    static final FString Lit56 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final SimpleSymbol Lit57 = ((SimpleSymbol) new SimpleSymbol("HorizontalArrangement18").readResolve());
    static final IntNum Lit58;
    static final FString Lit59 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final PairWithPosition Lit6;
    static final FString Lit60 = new FString("com.google.appinventor.components.runtime.Label");
    static final SimpleSymbol Lit61 = ((SimpleSymbol) new SimpleSymbol("Label11").readResolve());
    static final FString Lit62 = new FString("com.google.appinventor.components.runtime.Label");
    static final FString Lit63 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final SimpleSymbol Lit64 = ((SimpleSymbol) new SimpleSymbol("HorizontalArrangement19").readResolve());
    static final FString Lit65 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final FString Lit66 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit67 = ((SimpleSymbol) new SimpleSymbol("Button28").readResolve());
    static final FString Lit68 = new FString("com.google.appinventor.components.runtime.Button");
    static final PairWithPosition Lit69;
    static final PairWithPosition Lit7;
    static final SimpleSymbol Lit70 = ((SimpleSymbol) new SimpleSymbol("Button28$Click").readResolve());
    static final FString Lit71 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit72 = ((SimpleSymbol) new SimpleSymbol("Button29").readResolve());
    static final FString Lit73 = new FString("com.google.appinventor.components.runtime.Button");
    static final PairWithPosition Lit74;
    static final SimpleSymbol Lit75 = ((SimpleSymbol) new SimpleSymbol("Button29$Click").readResolve());
    static final FString Lit76 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit77 = ((SimpleSymbol) new SimpleSymbol("Button30").readResolve());
    static final FString Lit78 = new FString("com.google.appinventor.components.runtime.Button");
    static final PairWithPosition Lit79;
    static final SimpleSymbol Lit8 = ((SimpleSymbol) new SimpleSymbol("AppName").readResolve());
    static final SimpleSymbol Lit80 = ((SimpleSymbol) new SimpleSymbol("Button30$Click").readResolve());
    static final FString Lit81 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final SimpleSymbol Lit82 = ((SimpleSymbol) new SimpleSymbol("HorizontalArrangement20").readResolve());
    static final FString Lit83 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final FString Lit84 = new FString("com.google.appinventor.components.runtime.Label");
    static final SimpleSymbol Lit85 = ((SimpleSymbol) new SimpleSymbol("Label12").readResolve());
    static final IntNum Lit86;
    static final FString Lit87 = new FString("com.google.appinventor.components.runtime.Label");
    static final FString Lit88 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final SimpleSymbol Lit89 = ((SimpleSymbol) new SimpleSymbol("HorizontalArrangement21").readResolve());
    static final SimpleSymbol Lit9;
    static final FString Lit90 = new FString("com.google.appinventor.components.runtime.HorizontalArrangement");
    static final FString Lit91 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit92 = ((SimpleSymbol) new SimpleSymbol("Button31").readResolve());
    static final FString Lit93 = new FString("com.google.appinventor.components.runtime.Button");
    static final PairWithPosition Lit94;
    static final SimpleSymbol Lit95 = ((SimpleSymbol) new SimpleSymbol("Button31$Click").readResolve());
    static final FString Lit96 = new FString("com.google.appinventor.components.runtime.Button");
    static final SimpleSymbol Lit97 = ((SimpleSymbol) new SimpleSymbol("Button32").readResolve());
    static final FString Lit98 = new FString("com.google.appinventor.components.runtime.Button");
    static final PairWithPosition Lit99;
    public static Screen6 Screen6;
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
    static final ModuleMethod lambda$Fn42 = null;
    static final ModuleMethod lambda$Fn43 = null;
    static final ModuleMethod lambda$Fn44 = null;
    static final ModuleMethod lambda$Fn45 = null;
    static final ModuleMethod lambda$Fn46 = null;
    static final ModuleMethod lambda$Fn47 = null;
    static final ModuleMethod lambda$Fn48 = null;
    static final ModuleMethod lambda$Fn49 = null;
    static final ModuleMethod lambda$Fn5 = null;
    static final ModuleMethod lambda$Fn50 = null;
    static final ModuleMethod lambda$Fn51 = null;
    static final ModuleMethod lambda$Fn6 = null;
    static final ModuleMethod lambda$Fn7 = null;
    static final ModuleMethod lambda$Fn8 = null;
    static final ModuleMethod lambda$Fn9 = null;
    public Boolean $Stdebug$Mnform$St;
    public final ModuleMethod $define;
    public Button Button25;
    public final ModuleMethod Button25$Click;
    public Button Button26;
    public final ModuleMethod Button26$Click;
    public Button Button27;
    public final ModuleMethod Button27$Click;
    public Button Button28;
    public final ModuleMethod Button28$Click;
    public Button Button29;
    public final ModuleMethod Button29$Click;
    public Button Button30;
    public final ModuleMethod Button30$Click;
    public Button Button31;
    public final ModuleMethod Button31$Click;
    public Button Button32;
    public final ModuleMethod Button32$Click;
    public Button Button33;
    public final ModuleMethod Button33$Click;
    public Button Button34;
    public final ModuleMethod Button34$Click;
    public Button Button35;
    public final ModuleMethod Button35$Click;
    public Button Button36;
    public final ModuleMethod Button36$Click;
    public Button Button37;
    public final ModuleMethod Button37$Click;
    public Button Button38;
    public final ModuleMethod Button38$Click;
    public Button Button39;
    public final ModuleMethod Button39$Click;
    public Button Button40;
    public final ModuleMethod Button40$Click;
    public HorizontalArrangement HorizontalArrangement16;
    public HorizontalArrangement HorizontalArrangement17;
    public HorizontalArrangement HorizontalArrangement18;
    public HorizontalArrangement HorizontalArrangement19;
    public HorizontalArrangement HorizontalArrangement20;
    public HorizontalArrangement HorizontalArrangement21;
    public HorizontalArrangement HorizontalArrangement22;
    public HorizontalArrangement HorizontalArrangement23;
    public HorizontalArrangement HorizontalArrangement24;
    public Label Label10;
    public Label Label11;
    public Label Label12;
    public Label Label13;
    public Label Label14;
    public Label Label15;
    public TinyDB TinyDB1;
    public VerticalArrangement VerticalArrangement3;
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
        SimpleSymbol simpleSymbol = (SimpleSymbol) new SimpleSymbol("any").readResolve();
        Lit190 = simpleSymbol;
        SimpleSymbol simpleSymbol2 = (SimpleSymbol) new SimpleSymbol(PropertyTypeConstants.PROPERTY_TYPE_TEXT).readResolve();
        Lit9 = simpleSymbol2;
        Lit172 = PairWithPosition.make(simpleSymbol2, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 1131088);
        Lit171 = PairWithPosition.make(simpleSymbol2, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 1130980);
        SimpleSymbol simpleSymbol3 = (SimpleSymbol) new SimpleSymbol("number").readResolve();
        Lit20 = simpleSymbol3;
        Lit170 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 1130888), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 1130880);
        Lit168 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 1130800), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 1130792);
        Lit167 = PairWithPosition.make(simpleSymbol2, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 1130671);
        Lit166 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 1130580), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 1130572);
        int[] iArr = new int[2];
        iArr[0] = -1;
        Lit163 = IntNum.make(iArr);
        int[] iArr2 = new int[2];
        iArr2[0] = -16777216;
        Lit158 = IntNum.make(iArr2);
        Lit151 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 1040481), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 1040473);
        Lit146 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 1003617), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 1003609);
        Lit141 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 966753), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 966745);
        int[] iArr3 = new int[2];
        iArr3[0] = -1;
        Lit133 = IntNum.make(iArr3);
        Lit129 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 872545), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 872537);
        Lit124 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 835681), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 835673);
        Lit119 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 798817), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 798809);
        int[] iArr4 = new int[2];
        iArr4[0] = -1;
        Lit111 = IntNum.make(iArr4);
        Lit104 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 684129), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 684121);
        Lit99 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 647265), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 647257);
        Lit94 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 610401), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 610393);
        int[] iArr5 = new int[2];
        iArr5[0] = -1;
        Lit86 = IntNum.make(iArr5);
        Lit79 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 495713), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 495705);
        Lit74 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 458849), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 458841);
        Lit69 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 421985), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 421977);
        int[] iArr6 = new int[2];
        iArr6[0] = -1;
        Lit58 = IntNum.make(iArr6);
        Lit54 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 307297), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 307289);
        Lit48 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 270433), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 270425);
        Lit41 = PairWithPosition.make(simpleSymbol3, PairWithPosition.make(simpleSymbol3, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 233569), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 233561);
        int[] iArr7 = new int[2];
        iArr7[0] = -1;
        Lit31 = IntNum.make(iArr7);
        int[] iArr8 = new int[2];
        iArr8[0] = -42098;
        Lit19 = IntNum.make(iArr8);
        Lit7 = PairWithPosition.make(simpleSymbol2, PairWithPosition.make(simpleSymbol, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 32870), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 32864);
        Lit6 = PairWithPosition.make(simpleSymbol2, PairWithPosition.make(simpleSymbol, LList.Empty, "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 32870), "/tmp/1722079811487_1446987168346668032-0/youngandroidproject/../src/appinventor/ai_unknowngrl99/Heart_Health/Screen6.yail", 32864);
    }

    public Screen6() {
        ModuleInfo.register(this);
        frame frame2 = new frame();
        frame2.$main = this;
        this.get$Mnsimple$Mnname = new ModuleMethod(frame2, 1, Lit176, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.onCreate = new ModuleMethod(frame2, 2, "onCreate", FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.android$Mnlog$Mnform = new ModuleMethod(frame2, 3, Lit177, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.add$Mnto$Mnform$Mnenvironment = new ModuleMethod(frame2, 4, Lit178, 8194);
        this.lookup$Mnin$Mnform$Mnenvironment = new ModuleMethod(frame2, 5, Lit179, 8193);
        this.is$Mnbound$Mnin$Mnform$Mnenvironment = new ModuleMethod(frame2, 7, Lit180, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.add$Mnto$Mnglobal$Mnvar$Mnenvironment = new ModuleMethod(frame2, 8, Lit181, 8194);
        this.add$Mnto$Mnevents = new ModuleMethod(frame2, 9, Lit182, 8194);
        this.add$Mnto$Mncomponents = new ModuleMethod(frame2, 10, Lit183, 16388);
        this.add$Mnto$Mnglobal$Mnvars = new ModuleMethod(frame2, 11, Lit184, 8194);
        this.add$Mnto$Mnform$Mndo$Mnafter$Mncreation = new ModuleMethod(frame2, 12, Lit185, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.send$Mnerror = new ModuleMethod(frame2, 13, Lit186, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.process$Mnexception = new ModuleMethod(frame2, 14, "process-exception", FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        this.dispatchEvent = new ModuleMethod(frame2, 15, Lit187, 16388);
        this.dispatchGenericEvent = new ModuleMethod(frame2, 16, Lit188, 16388);
        this.lookup$Mnhandler = new ModuleMethod(frame2, 17, Lit189, 8194);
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
        this.Button25$Click = new ModuleMethod(frame2, 28, Lit42, 0);
        lambda$Fn10 = new ModuleMethod(frame2, 29, (Object) null, 0);
        lambda$Fn11 = new ModuleMethod(frame2, 30, (Object) null, 0);
        this.Button26$Click = new ModuleMethod(frame2, 31, Lit49, 0);
        lambda$Fn12 = new ModuleMethod(frame2, 32, (Object) null, 0);
        lambda$Fn13 = new ModuleMethod(frame2, 33, (Object) null, 0);
        this.Button27$Click = new ModuleMethod(frame2, 34, Lit55, 0);
        lambda$Fn14 = new ModuleMethod(frame2, 35, (Object) null, 0);
        lambda$Fn15 = new ModuleMethod(frame2, 36, (Object) null, 0);
        lambda$Fn16 = new ModuleMethod(frame2, 37, (Object) null, 0);
        lambda$Fn17 = new ModuleMethod(frame2, 38, (Object) null, 0);
        lambda$Fn18 = new ModuleMethod(frame2, 39, (Object) null, 0);
        lambda$Fn19 = new ModuleMethod(frame2, 40, (Object) null, 0);
        this.Button28$Click = new ModuleMethod(frame2, 41, Lit70, 0);
        lambda$Fn20 = new ModuleMethod(frame2, 42, (Object) null, 0);
        lambda$Fn21 = new ModuleMethod(frame2, 43, (Object) null, 0);
        this.Button29$Click = new ModuleMethod(frame2, 44, Lit75, 0);
        lambda$Fn22 = new ModuleMethod(frame2, 45, (Object) null, 0);
        lambda$Fn23 = new ModuleMethod(frame2, 46, (Object) null, 0);
        this.Button30$Click = new ModuleMethod(frame2, 47, Lit80, 0);
        lambda$Fn24 = new ModuleMethod(frame2, 48, (Object) null, 0);
        lambda$Fn25 = new ModuleMethod(frame2, 49, (Object) null, 0);
        lambda$Fn26 = new ModuleMethod(frame2, 50, (Object) null, 0);
        lambda$Fn27 = new ModuleMethod(frame2, 51, (Object) null, 0);
        this.Button31$Click = new ModuleMethod(frame2, 52, Lit95, 0);
        lambda$Fn28 = new ModuleMethod(frame2, 53, (Object) null, 0);
        lambda$Fn29 = new ModuleMethod(frame2, 54, (Object) null, 0);
        this.Button32$Click = new ModuleMethod(frame2, 55, Lit100, 0);
        lambda$Fn30 = new ModuleMethod(frame2, 56, (Object) null, 0);
        lambda$Fn31 = new ModuleMethod(frame2, 57, (Object) null, 0);
        this.Button33$Click = new ModuleMethod(frame2, 58, Lit105, 0);
        lambda$Fn32 = new ModuleMethod(frame2, 59, (Object) null, 0);
        lambda$Fn33 = new ModuleMethod(frame2, 60, (Object) null, 0);
        lambda$Fn34 = new ModuleMethod(frame2, 61, (Object) null, 0);
        lambda$Fn35 = new ModuleMethod(frame2, 62, (Object) null, 0);
        this.Button34$Click = new ModuleMethod(frame2, 63, Lit120, 0);
        lambda$Fn36 = new ModuleMethod(frame2, 64, (Object) null, 0);
        lambda$Fn37 = new ModuleMethod(frame2, 65, (Object) null, 0);
        this.Button35$Click = new ModuleMethod(frame2, 66, Lit125, 0);
        lambda$Fn38 = new ModuleMethod(frame2, 67, (Object) null, 0);
        lambda$Fn39 = new ModuleMethod(frame2, 68, (Object) null, 0);
        this.Button36$Click = new ModuleMethod(frame2, 69, Lit130, 0);
        lambda$Fn40 = new ModuleMethod(frame2, 70, (Object) null, 0);
        lambda$Fn41 = new ModuleMethod(frame2, 71, (Object) null, 0);
        lambda$Fn42 = new ModuleMethod(frame2, 72, (Object) null, 0);
        lambda$Fn43 = new ModuleMethod(frame2, 73, (Object) null, 0);
        this.Button37$Click = new ModuleMethod(frame2, 74, Lit142, 0);
        lambda$Fn44 = new ModuleMethod(frame2, 75, (Object) null, 0);
        lambda$Fn45 = new ModuleMethod(frame2, 76, (Object) null, 0);
        this.Button38$Click = new ModuleMethod(frame2, 77, Lit147, 0);
        lambda$Fn46 = new ModuleMethod(frame2, 78, (Object) null, 0);
        lambda$Fn47 = new ModuleMethod(frame2, 79, (Object) null, 0);
        this.Button39$Click = new ModuleMethod(frame2, 80, Lit153, 0);
        lambda$Fn48 = new ModuleMethod(frame2, 81, (Object) null, 0);
        lambda$Fn49 = new ModuleMethod(frame2, 82, (Object) null, 0);
        lambda$Fn50 = new ModuleMethod(frame2, 83, (Object) null, 0);
        lambda$Fn51 = new ModuleMethod(frame2, 84, (Object) null, 0);
        this.Button40$Click = new ModuleMethod(frame2, 85, Lit173, 0);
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
        Screen6 = null;
        this.form$Mnname$Mnsymbol = simpleSymbol;
        this.events$Mnto$Mnregister = LList.Empty;
        this.components$Mnto$Mncreate = LList.Empty;
        this.global$Mnvars$Mnto$Mncreate = LList.Empty;
        this.form$Mndo$Mnafter$Mncreation = LList.Empty;
        runtime.$instance.run();
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addGlobalVarToCurrentFormEnvironment(Lit3, runtime.callComponentMethod(Lit4, Lit5, LList.list2("value1", "empty"), Lit6)), $result);
        } else {
            addToGlobalVars(Lit3, lambda$Fn2);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            SimpleSymbol simpleSymbol2 = Lit8;
            SimpleSymbol simpleSymbol3 = Lit9;
            runtime.setAndCoerceProperty$Ex(simpleSymbol, simpleSymbol2, "hd", simpleSymbol3);
            runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit10, "unspecified", simpleSymbol3);
            runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit11, Boolean.TRUE, Lit12);
            runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit13, "Responsive", simpleSymbol3);
            runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit14, "Classic", simpleSymbol3);
            Values.writeValues(runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit15, "Survey", simpleSymbol3), $result);
        } else {
            addToFormDoAfterCreation(new Promise(lambda$Fn3));
        }
        this.VerticalArrangement3 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(simpleSymbol, Lit16, Lit17, lambda$Fn4), $result);
        } else {
            addToComponents(simpleSymbol, Lit25, Lit17, lambda$Fn5);
        }
        this.HorizontalArrangement16 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit17, Lit26, Lit27, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit17, Lit28, Lit27, Boolean.FALSE);
        }
        this.Label10 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit27, Lit29, Lit30, lambda$Fn6), $result);
        } else {
            addToComponents(Lit27, Lit33, Lit30, lambda$Fn7);
        }
        this.HorizontalArrangement17 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit17, Lit34, Lit35, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit17, Lit36, Lit35, Boolean.FALSE);
        }
        this.Button25 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit35, Lit37, Lit38, lambda$Fn8), $result);
        } else {
            addToComponents(Lit35, Lit39, Lit38, lambda$Fn9);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit42, this.Button25$Click);
        } else {
            addToFormEnvironment(Lit42, this.Button25$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button25", "Click");
        } else {
            addToEvents(Lit38, Lit43);
        }
        this.Button26 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit35, Lit44, Lit45, lambda$Fn10), $result);
        } else {
            addToComponents(Lit35, Lit46, Lit45, lambda$Fn11);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit49, this.Button26$Click);
        } else {
            addToFormEnvironment(Lit49, this.Button26$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button26", "Click");
        } else {
            addToEvents(Lit45, Lit43);
        }
        this.Button27 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit35, Lit50, Lit51, lambda$Fn12), $result);
        } else {
            addToComponents(Lit35, Lit52, Lit51, lambda$Fn13);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit55, this.Button27$Click);
        } else {
            addToFormEnvironment(Lit55, this.Button27$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button27", "Click");
        } else {
            addToEvents(Lit51, Lit43);
        }
        this.HorizontalArrangement18 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit17, Lit56, Lit57, lambda$Fn14), $result);
        } else {
            addToComponents(Lit17, Lit59, Lit57, lambda$Fn15);
        }
        this.Label11 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit57, Lit60, Lit61, lambda$Fn16), $result);
        } else {
            addToComponents(Lit57, Lit62, Lit61, lambda$Fn17);
        }
        this.HorizontalArrangement19 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit17, Lit63, Lit64, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit17, Lit65, Lit64, Boolean.FALSE);
        }
        this.Button28 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit64, Lit66, Lit67, lambda$Fn18), $result);
        } else {
            addToComponents(Lit64, Lit68, Lit67, lambda$Fn19);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit70, this.Button28$Click);
        } else {
            addToFormEnvironment(Lit70, this.Button28$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button28", "Click");
        } else {
            addToEvents(Lit67, Lit43);
        }
        this.Button29 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit64, Lit71, Lit72, lambda$Fn20), $result);
        } else {
            addToComponents(Lit64, Lit73, Lit72, lambda$Fn21);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit75, this.Button29$Click);
        } else {
            addToFormEnvironment(Lit75, this.Button29$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button29", "Click");
        } else {
            addToEvents(Lit72, Lit43);
        }
        this.Button30 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit64, Lit76, Lit77, lambda$Fn22), $result);
        } else {
            addToComponents(Lit64, Lit78, Lit77, lambda$Fn23);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit80, this.Button30$Click);
        } else {
            addToFormEnvironment(Lit80, this.Button30$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button30", "Click");
        } else {
            addToEvents(Lit77, Lit43);
        }
        this.HorizontalArrangement20 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit17, Lit81, Lit82, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit17, Lit83, Lit82, Boolean.FALSE);
        }
        this.Label12 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit82, Lit84, Lit85, lambda$Fn24), $result);
        } else {
            addToComponents(Lit82, Lit87, Lit85, lambda$Fn25);
        }
        this.HorizontalArrangement21 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit17, Lit88, Lit89, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit17, Lit90, Lit89, Boolean.FALSE);
        }
        this.Button31 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit89, Lit91, Lit92, lambda$Fn26), $result);
        } else {
            addToComponents(Lit89, Lit93, Lit92, lambda$Fn27);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit95, this.Button31$Click);
        } else {
            addToFormEnvironment(Lit95, this.Button31$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button31", "Click");
        } else {
            addToEvents(Lit92, Lit43);
        }
        this.Button32 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit89, Lit96, Lit97, lambda$Fn28), $result);
        } else {
            addToComponents(Lit89, Lit98, Lit97, lambda$Fn29);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit100, this.Button32$Click);
        } else {
            addToFormEnvironment(Lit100, this.Button32$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button32", "Click");
        } else {
            addToEvents(Lit97, Lit43);
        }
        this.Button33 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit89, Lit101, Lit102, lambda$Fn30), $result);
        } else {
            addToComponents(Lit89, Lit103, Lit102, lambda$Fn31);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit105, this.Button33$Click);
        } else {
            addToFormEnvironment(Lit105, this.Button33$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button33", "Click");
        } else {
            addToEvents(Lit102, Lit43);
        }
        this.HorizontalArrangement22 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit17, Lit106, Lit107, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit17, Lit108, Lit107, Boolean.FALSE);
        }
        this.Label13 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit107, Lit109, Lit110, lambda$Fn32), $result);
        } else {
            addToComponents(Lit107, Lit112, Lit110, lambda$Fn33);
        }
        this.HorizontalArrangement23 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit17, Lit113, Lit114, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit17, Lit115, Lit114, Boolean.FALSE);
        }
        this.Button34 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit114, Lit116, Lit117, lambda$Fn34), $result);
        } else {
            addToComponents(Lit114, Lit118, Lit117, lambda$Fn35);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit120, this.Button34$Click);
        } else {
            addToFormEnvironment(Lit120, this.Button34$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button34", "Click");
        } else {
            addToEvents(Lit117, Lit43);
        }
        this.Button35 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit114, Lit121, Lit122, lambda$Fn36), $result);
        } else {
            addToComponents(Lit114, Lit123, Lit122, lambda$Fn37);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit125, this.Button35$Click);
        } else {
            addToFormEnvironment(Lit125, this.Button35$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button35", "Click");
        } else {
            addToEvents(Lit122, Lit43);
        }
        this.Button36 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit114, Lit126, Lit127, lambda$Fn38), $result);
        } else {
            addToComponents(Lit114, Lit128, Lit127, lambda$Fn39);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit130, this.Button36$Click);
        } else {
            addToFormEnvironment(Lit130, this.Button36$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button36", "Click");
        } else {
            addToEvents(Lit127, Lit43);
        }
        this.Label14 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit17, Lit131, Lit132, lambda$Fn40), $result);
        } else {
            addToComponents(Lit17, Lit134, Lit132, lambda$Fn41);
        }
        this.HorizontalArrangement24 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit17, Lit135, Lit136, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit17, Lit137, Lit136, Boolean.FALSE);
        }
        this.Button37 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit136, Lit138, Lit139, lambda$Fn42), $result);
        } else {
            addToComponents(Lit136, Lit140, Lit139, lambda$Fn43);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit142, this.Button37$Click);
        } else {
            addToFormEnvironment(Lit142, this.Button37$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button37", "Click");
        } else {
            addToEvents(Lit139, Lit43);
        }
        this.Button38 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit136, Lit143, Lit144, lambda$Fn44), $result);
        } else {
            addToComponents(Lit136, Lit145, Lit144, lambda$Fn45);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit147, this.Button38$Click);
        } else {
            addToFormEnvironment(Lit147, this.Button38$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button38", "Click");
        } else {
            addToEvents(Lit144, Lit43);
        }
        this.Button39 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit136, Lit148, Lit149, lambda$Fn46), $result);
        } else {
            addToComponents(Lit136, Lit150, Lit149, lambda$Fn47);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit153, this.Button39$Click);
        } else {
            addToFormEnvironment(Lit153, this.Button39$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button39", "Click");
        } else {
            addToEvents(Lit149, Lit43);
        }
        this.Label15 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit17, Lit154, Lit152, Boolean.FALSE), $result);
        } else {
            addToComponents(Lit17, Lit155, Lit152, Boolean.FALSE);
        }
        this.Button40 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(Lit17, Lit156, Lit157, lambda$Fn48), $result);
        } else {
            addToComponents(Lit17, Lit164, Lit157, lambda$Fn49);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            runtime.addToCurrentFormEnvironment(Lit173, this.Button40$Click);
        } else {
            addToFormEnvironment(Lit173, this.Button40$Click);
        }
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            EventDispatcher.registerEventForDelegation((HandlesEventDispatching) runtime.$Stthis$Mnform$St, "Button40", "Click");
        } else {
            addToEvents(Lit157, Lit43);
        }
        this.TinyDB1 = null;
        if (runtime.$Stthis$Mnis$Mnthe$Mnrepl$St != Boolean.FALSE) {
            Values.writeValues(runtime.addComponentWithinRepl(simpleSymbol, Lit174, Lit4, Boolean.FALSE), $result);
        } else {
            addToComponents(simpleSymbol, Lit175, Lit4, Boolean.FALSE);
        }
        runtime.initRuntime();
    }

    static Object lambda3() {
        return runtime.callComponentMethod(Lit4, Lit5, LList.list2("value1", "empty"), Lit7);
    }

    static Object lambda4() {
        SimpleSymbol simpleSymbol = Lit0;
        SimpleSymbol simpleSymbol2 = Lit8;
        SimpleSymbol simpleSymbol3 = Lit9;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, simpleSymbol2, "hd", simpleSymbol3);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit10, "unspecified", simpleSymbol3);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit11, Boolean.TRUE, Lit12);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit13, "Responsive", simpleSymbol3);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit14, "Classic", simpleSymbol3);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit15, "Survey", simpleSymbol3);
    }

    static Object lambda5() {
        SimpleSymbol simpleSymbol = Lit17;
        SimpleSymbol simpleSymbol2 = Lit18;
        IntNum intNum = Lit19;
        SimpleSymbol simpleSymbol3 = Lit20;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, simpleSymbol2, intNum, simpleSymbol3);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit21, Lit22, simpleSymbol3);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit23, Lit24, simpleSymbol3);
    }

    static Object lambda6() {
        SimpleSymbol simpleSymbol = Lit17;
        SimpleSymbol simpleSymbol2 = Lit18;
        IntNum intNum = Lit19;
        SimpleSymbol simpleSymbol3 = Lit20;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, simpleSymbol2, intNum, simpleSymbol3);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit21, Lit22, simpleSymbol3);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit23, Lit24, simpleSymbol3);
    }

    static Object lambda7() {
        SimpleSymbol simpleSymbol = Lit30;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit18, Lit31, Lit20);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit32, "Is there a history of heart disease in your family?\n", Lit9);
    }

    static Object lambda8() {
        SimpleSymbol simpleSymbol = Lit30;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit18, Lit31, Lit20);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit32, "Is there a history of heart disease in your family?\n", Lit9);
    }

    static Object lambda10() {
        return runtime.setAndCoerceProperty$Ex(Lit38, Lit32, "Parents", Lit9);
    }

    static Object lambda9() {
        return runtime.setAndCoerceProperty$Ex(Lit38, Lit32, "Parents", Lit9);
    }

    public Object Button25$Click() {
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit3;
        return runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit40), Lit41, "+"));
    }

    static Object lambda11() {
        return runtime.setAndCoerceProperty$Ex(Lit45, Lit32, "Relatives", Lit9);
    }

    static Object lambda12() {
        return runtime.setAndCoerceProperty$Ex(Lit45, Lit32, "Relatives", Lit9);
    }

    public Object Button26$Click() {
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit3;
        return runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit47), Lit48, "+"));
    }

    static Object lambda13() {
        return runtime.setAndCoerceProperty$Ex(Lit51, Lit32, "No / Not known", Lit9);
    }

    static Object lambda14() {
        return runtime.setAndCoerceProperty$Ex(Lit51, Lit32, "No / Not known", Lit9);
    }

    public Object Button27$Click() {
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit3;
        return runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit53), Lit54, "+"));
    }

    static Object lambda15() {
        return runtime.setAndCoerceProperty$Ex(Lit57, Lit18, Lit58, Lit20);
    }

    static Object lambda16() {
        return runtime.setAndCoerceProperty$Ex(Lit57, Lit18, Lit58, Lit20);
    }

    static Object lambda17() {
        return runtime.setAndCoerceProperty$Ex(Lit61, Lit32, "Do you exercise regularly?", Lit9);
    }

    static Object lambda18() {
        return runtime.setAndCoerceProperty$Ex(Lit61, Lit32, "Do you exercise regularly?", Lit9);
    }

    static Object lambda19() {
        return runtime.setAndCoerceProperty$Ex(Lit67, Lit32, "Yes", Lit9);
    }

    static Object lambda20() {
        return runtime.setAndCoerceProperty$Ex(Lit67, Lit32, "Yes", Lit9);
    }

    public Object Button28$Click() {
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit3;
        return runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit40), Lit69, "+"));
    }

    static Object lambda21() {
        return runtime.setAndCoerceProperty$Ex(Lit72, Lit32, "Rarely", Lit9);
    }

    static Object lambda22() {
        return runtime.setAndCoerceProperty$Ex(Lit72, Lit32, "Rarely", Lit9);
    }

    public Object Button29$Click() {
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit3;
        return runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit47), Lit74, "+"));
    }

    static Object lambda23() {
        return runtime.setAndCoerceProperty$Ex(Lit77, Lit32, "No", Lit9);
    }

    static Object lambda24() {
        return runtime.setAndCoerceProperty$Ex(Lit77, Lit32, "No", Lit9);
    }

    public Object Button30$Click() {
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit3;
        return runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit53), Lit79, "+"));
    }

    static Object lambda25() {
        SimpleSymbol simpleSymbol = Lit85;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit18, Lit86, Lit20);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit32, "How often do you eat high fat and fried foods?", Lit9);
    }

    static Object lambda26() {
        SimpleSymbol simpleSymbol = Lit85;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit18, Lit86, Lit20);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit32, "How often do you eat high fat and fried foods?", Lit9);
    }

    static Object lambda27() {
        return runtime.setAndCoerceProperty$Ex(Lit92, Lit32, "Everyday", Lit9);
    }

    static Object lambda28() {
        return runtime.setAndCoerceProperty$Ex(Lit92, Lit32, "Everyday", Lit9);
    }

    public Object Button31$Click() {
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit3;
        return runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit40), Lit94, "+"));
    }

    static Object lambda29() {
        return runtime.setAndCoerceProperty$Ex(Lit97, Lit32, "2/3 times week", Lit9);
    }

    static Object lambda30() {
        return runtime.setAndCoerceProperty$Ex(Lit97, Lit32, "2/3 times week", Lit9);
    }

    public Object Button32$Click() {
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit3;
        return runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit47), Lit99, "+"));
    }

    static Object lambda31() {
        return runtime.setAndCoerceProperty$Ex(Lit102, Lit32, "Once a week/less", Lit9);
    }

    static Object lambda32() {
        return runtime.setAndCoerceProperty$Ex(Lit102, Lit32, "Once a week/less", Lit9);
    }

    public Object Button33$Click() {
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit3;
        return runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit53), Lit104, "+"));
    }

    static Object lambda33() {
        SimpleSymbol simpleSymbol = Lit110;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit18, Lit111, Lit20);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit32, "How is your weight?", Lit9);
    }

    static Object lambda34() {
        SimpleSymbol simpleSymbol = Lit110;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit18, Lit111, Lit20);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit32, "How is your weight?", Lit9);
    }

    static Object lambda35() {
        return runtime.setAndCoerceProperty$Ex(Lit117, Lit32, "Overweight", Lit9);
    }

    static Object lambda36() {
        return runtime.setAndCoerceProperty$Ex(Lit117, Lit32, "Overweight", Lit9);
    }

    public Object Button34$Click() {
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit3;
        return runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit40), Lit119, "+"));
    }

    static Object lambda37() {
        return runtime.setAndCoerceProperty$Ex(Lit122, Lit32, "Underweight", Lit9);
    }

    static Object lambda38() {
        return runtime.setAndCoerceProperty$Ex(Lit122, Lit32, "Underweight", Lit9);
    }

    public Object Button35$Click() {
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit3;
        return runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit47), Lit124, "+"));
    }

    static Object lambda39() {
        return runtime.setAndCoerceProperty$Ex(Lit127, Lit32, "Healthy weight", Lit9);
    }

    static Object lambda40() {
        return runtime.setAndCoerceProperty$Ex(Lit127, Lit32, "Healthy weight", Lit9);
    }

    public Object Button36$Click() {
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit3;
        return runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit53), Lit129, "+"));
    }

    static Object lambda41() {
        SimpleSymbol simpleSymbol = Lit132;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit18, Lit133, Lit20);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit32, "Select the number of other medical conditions applicable \n such as diabetes or others?", Lit9);
    }

    static Object lambda42() {
        SimpleSymbol simpleSymbol = Lit132;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit18, Lit133, Lit20);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit32, "Select the number of other medical conditions applicable \n such as diabetes or others?", Lit9);
    }

    static Object lambda43() {
        return runtime.setAndCoerceProperty$Ex(Lit139, Lit32, "2 or more", Lit9);
    }

    static Object lambda44() {
        return runtime.setAndCoerceProperty$Ex(Lit139, Lit32, "2 or more", Lit9);
    }

    public Object Button37$Click() {
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit3;
        return runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit40), Lit141, "+"));
    }

    static Object lambda45() {
        return runtime.setAndCoerceProperty$Ex(Lit144, Lit32, Component.TYPEFACE_SANSSERIF, Lit9);
    }

    static Object lambda46() {
        return runtime.setAndCoerceProperty$Ex(Lit144, Lit32, Component.TYPEFACE_SANSSERIF, Lit9);
    }

    public Object Button38$Click() {
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit3;
        return runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit47), Lit146, "+"));
    }

    static Object lambda47() {
        return runtime.setAndCoerceProperty$Ex(Lit149, Lit32, "None", Lit9);
    }

    static Object lambda48() {
        return runtime.setAndCoerceProperty$Ex(Lit149, Lit32, "None", Lit9);
    }

    public Object Button39$Click() {
        runtime.setThisForm();
        SimpleSymbol simpleSymbol = Lit3;
        runtime.addGlobalVarToCurrentFormEnvironment(simpleSymbol, runtime.callYailPrimitive(AddOp.$Pl, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit53), Lit151, "+"));
        return runtime.setAndCoerceProperty$Ex(Lit152, Lit32, runtime.lookupGlobalVarInCurrentFormEnvironment(simpleSymbol, runtime.$Stthe$Mnnull$Mnvalue$St), Lit9);
    }

    static Object lambda49() {
        SimpleSymbol simpleSymbol = Lit157;
        SimpleSymbol simpleSymbol2 = Lit18;
        IntNum intNum = Lit158;
        SimpleSymbol simpleSymbol3 = Lit20;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, simpleSymbol2, intNum, simpleSymbol3);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit159, Boolean.TRUE, Lit12);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit160, Lit161, simpleSymbol3);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit32, "Submit", Lit9);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit162, Lit163, simpleSymbol3);
    }

    static Object lambda50() {
        SimpleSymbol simpleSymbol = Lit157;
        SimpleSymbol simpleSymbol2 = Lit18;
        IntNum intNum = Lit158;
        SimpleSymbol simpleSymbol3 = Lit20;
        runtime.setAndCoerceProperty$Ex(simpleSymbol, simpleSymbol2, intNum, simpleSymbol3);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit159, Boolean.TRUE, Lit12);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit160, Lit161, simpleSymbol3);
        runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit32, "Submit", Lit9);
        return runtime.setAndCoerceProperty$Ex(simpleSymbol, Lit162, Lit163, simpleSymbol3);
    }

    public Object Button40$Click() {
        ModuleMethod moduleMethod;
        Pair list1;
        PairWithPosition pairWithPosition;
        runtime.setThisForm();
        if (runtime.callYailPrimitive(Scheme.numLEq, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit3, runtime.$Stthe$Mnnull$Mnvalue$St), Lit165), Lit166, "<=") != Boolean.FALSE) {
            moduleMethod = runtime.open$Mnanother$Mnscreen;
            list1 = LList.list1("r1");
            pairWithPosition = Lit167;
        } else {
            if (runtime.processAndDelayed$V(new Object[]{lambda$Fn50, lambda$Fn51}) != Boolean.FALSE) {
                moduleMethod = runtime.open$Mnanother$Mnscreen;
                list1 = LList.list1("r2");
                pairWithPosition = Lit171;
            } else {
                moduleMethod = runtime.open$Mnanother$Mnscreen;
                list1 = LList.list1("r3");
                pairWithPosition = Lit172;
            }
        }
        return runtime.callYailPrimitive(moduleMethod, list1, pairWithPosition, "open another screen");
    }

    static Object lambda51() {
        return runtime.callYailPrimitive(Scheme.numGrt, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit3, runtime.$Stthe$Mnnull$Mnvalue$St), Lit165), Lit168, ">");
    }

    static Object lambda52() {
        return runtime.callYailPrimitive(Scheme.numLEq, LList.list2(runtime.lookupGlobalVarInCurrentFormEnvironment(Lit3, runtime.$Stthe$Mnnull$Mnvalue$St), Lit169), Lit170, "<=");
    }

    /* compiled from: Screen6.yail */
    public class frame extends ModuleBody {
        Screen6 $main;

        public int match1(ModuleMethod moduleMethod, Object obj, CallContext callContext) {
            switch (moduleMethod.selector) {
                case 1:
                    callContext.value1 = obj;
                    callContext.proc = moduleMethod;
                    callContext.pc = 1;
                    return 0;
                case 2:
                    if (!(obj instanceof Screen6)) {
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
                    if (!(obj instanceof Screen6)) {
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
                    if (!(obj instanceof Screen6)) {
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
                    if (!(obj instanceof Screen6)) {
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
                    Screen6 screen6 = this.$main;
                    try {
                        Component component = (Component) obj;
                        try {
                            String str = (String) obj2;
                            try {
                                if (obj3 == Boolean.FALSE) {
                                    z = false;
                                }
                                try {
                                    screen6.dispatchGenericEvent(component, str, z, (Object[]) obj4);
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
                    return Screen6.lambda2();
                case 19:
                    this.$main.$define();
                    return Values.empty;
                case 20:
                    return Screen6.lambda3();
                case 21:
                    return Screen6.lambda4();
                case 22:
                    return Screen6.lambda5();
                case 23:
                    return Screen6.lambda6();
                case 24:
                    return Screen6.lambda7();
                case 25:
                    return Screen6.lambda8();
                case 26:
                    return Screen6.lambda9();
                case 27:
                    return Screen6.lambda10();
                case 28:
                    return this.$main.Button25$Click();
                case 29:
                    return Screen6.lambda11();
                case 30:
                    return Screen6.lambda12();
                case 31:
                    return this.$main.Button26$Click();
                case 32:
                    return Screen6.lambda13();
                case 33:
                    return Screen6.lambda14();
                case 34:
                    return this.$main.Button27$Click();
                case 35:
                    return Screen6.lambda15();
                case 36:
                    return Screen6.lambda16();
                case 37:
                    return Screen6.lambda17();
                case 38:
                    return Screen6.lambda18();
                case 39:
                    return Screen6.lambda19();
                case 40:
                    return Screen6.lambda20();
                case 41:
                    return this.$main.Button28$Click();
                case 42:
                    return Screen6.lambda21();
                case 43:
                    return Screen6.lambda22();
                case 44:
                    return this.$main.Button29$Click();
                case 45:
                    return Screen6.lambda23();
                case 46:
                    return Screen6.lambda24();
                case 47:
                    return this.$main.Button30$Click();
                case 48:
                    return Screen6.lambda25();
                case 49:
                    return Screen6.lambda26();
                case 50:
                    return Screen6.lambda27();
                case 51:
                    return Screen6.lambda28();
                case 52:
                    return this.$main.Button31$Click();
                case 53:
                    return Screen6.lambda29();
                case 54:
                    return Screen6.lambda30();
                case 55:
                    return this.$main.Button32$Click();
                case 56:
                    return Screen6.lambda31();
                case 57:
                    return Screen6.lambda32();
                case 58:
                    return this.$main.Button33$Click();
                case 59:
                    return Screen6.lambda33();
                case 60:
                    return Screen6.lambda34();
                case 61:
                    return Screen6.lambda35();
                case 62:
                    return Screen6.lambda36();
                case 63:
                    return this.$main.Button34$Click();
                case 64:
                    return Screen6.lambda37();
                case 65:
                    return Screen6.lambda38();
                case 66:
                    return this.$main.Button35$Click();
                case 67:
                    return Screen6.lambda39();
                case 68:
                    return Screen6.lambda40();
                case 69:
                    return this.$main.Button36$Click();
                case 70:
                    return Screen6.lambda41();
                case 71:
                    return Screen6.lambda42();
                case 72:
                    return Screen6.lambda43();
                case 73:
                    return Screen6.lambda44();
                case 74:
                    return this.$main.Button37$Click();
                case 75:
                    return Screen6.lambda45();
                case 76:
                    return Screen6.lambda46();
                case 77:
                    return this.$main.Button38$Click();
                case 78:
                    return Screen6.lambda47();
                case 79:
                    return Screen6.lambda48();
                case 80:
                    return this.$main.Button39$Click();
                case 81:
                    return Screen6.lambda49();
                case 82:
                    return Screen6.lambda50();
                case 83:
                    return Screen6.lambda51();
                case 84:
                    return Screen6.lambda52();
                case 85:
                    return this.$main.Button40$Click();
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
                case 69:
                case 70:
                case 71:
                case 72:
                case 73:
                case 74:
                case 75:
                case 76:
                case 77:
                case 78:
                case 79:
                case 80:
                case 81:
                case 82:
                case 83:
                case 84:
                case 85:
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
        Screen6 = this;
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
