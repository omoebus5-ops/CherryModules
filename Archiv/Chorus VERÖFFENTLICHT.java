package com.makemoremoney.effectmodule1;


import voltage.controllers.*;
import voltage.core.*;
import voltage.core.Jack.JackType;
import voltage.sources.*;
import voltage.utility.*;
import voltage.processors.*;
import voltage.effects.*;
import java.awt.*;

//[user-imports]   Add your own imports here

import com.makemoremoney.filteredchorusclass.*;

// Filter Demo Module
// (C) 2018 Cherry Audio

//[/user-imports]


public class Chorus extends VoltageModule
//[user-inheritance]
//[/user-inheritance]
{

@SuppressWarnings("this-escape") 
public Chorus( long moduleID, VoltageObjects voltageObjects )
{
   super( moduleID, voltageObjects, "Crystalline Chorus", ModuleType.ModuleType_Effect, 1.8 );

   InitializeControls();


   canBeBypassed = true;
   SetSkin( "a85c4ba1c9a449b19bfa5ebe004d87de" );
}

void InitializeControls()
{

   rectangle0 = new VoltageRectangle( "rectangle0", "rectangle0", this );
   AddComponent( rectangle0 );
   rectangle0.SetWantsMouseNotifications( false );
   rectangle0.SetPosition( 0, 0 );
   rectangle0.SetSize( 199, 393 );
   rectangle0.SetRectangleColor( new Color( 101, 120, 154, 220 ) );
   rectangle0.SetBorderColor( new Color( 0, 0, 0, 255 ) );
   rectangle0.SetBorderSize( 0 );
   rectangle0.SetCornerSize( 0 );

   rectangle4 = new VoltageRectangle( "rectangle4", "rectangle4", this );
   AddComponent( rectangle4 );
   rectangle4.SetWantsMouseNotifications( false );
   rectangle4.SetPosition( 2, 94 );
   rectangle4.SetSize( 125, 210 );
   rectangle4.SetRectangleColor( new Color( 165, 165, 165, 7 ) );
   rectangle4.SetBorderColor( new Color( 141, 205, 208, 207 ) );
   rectangle4.SetBorderSize( 1 );
   rectangle4.SetCornerSize( 2 );

   line3 = new VoltageLine( "line3", "line3", this );
   AddComponent( line3 );
   line3.SetWantsMouseNotifications( false );
   line3.SetLineColor( new Color( 141, 205, 208, 127 ) );
   line3.SetLineWidth( (float)1 );
   line3.SetStartPosition( 121, 234 );
   line3.SetEndPosition( 121, 297 );
   line3.SetHasArrow( false );
   line3.SetArrowWidth( (float)8 );
   line3.SetArrowLength( (float)12 );

   rectangle5 = new VoltageRectangle( "rectangle5", "rectangle5", this );
   AddComponent( rectangle5 );
   rectangle5.SetWantsMouseNotifications( false );
   rectangle5.SetPosition( 2, 306 );
   rectangle5.SetSize( 125, 51 );
   rectangle5.SetRectangleColor( new Color( 165, 165, 165, 7 ) );
   rectangle5.SetBorderColor( new Color( 141, 205, 208, 207 ) );
   rectangle5.SetBorderSize( 1 );
   rectangle5.SetCornerSize( 2 );

   rectangle3 = new VoltageRectangle( "rectangle3", "rectangle3", this );
   AddComponent( rectangle3 );
   rectangle3.SetWantsMouseNotifications( false );
   rectangle3.SetPosition( 2, 29 );
   rectangle3.SetSize( 125, 63 );
   rectangle3.SetRectangleColor( new Color( 165, 165, 165, 7 ) );
   rectangle3.SetBorderColor( new Color( 141, 205, 208, 207 ) );
   rectangle3.SetBorderSize( 1 );
   rectangle3.SetCornerSize( 2 );

   audioInL = new VoltageAudioJack( "Audio Input", "Audio Input L", this, JackType.JackType_AudioInput );
   AddComponent( audioInL );
   audioInL.SetWantsMouseNotifications( false );
   audioInL.SetPosition( 13, 32 );
   audioInL.SetSize( 37, 37 );
   audioInL.SetSkin( "Jack Straight" );

   audioInR = new VoltageAudioJack( "Audio Input R", "Audio Input R", this, JackType.JackType_AudioInput );
   AddComponent( audioInR );
   audioInR.SetWantsMouseNotifications( false );
   audioInR.SetPosition( 79, 32 );
   audioInR.SetSize( 37, 37 );
   audioInR.SetSkin( "Jack Straight" );

   rmInput = new VoltageAudioJack( "Frequency Mod Input", "Rate Mod Input", this, JackType.JackType_AudioInput );
   AddComponent( rmInput );
   rmInput.SetWantsMouseNotifications( false );
   rmInput.SetPosition( 19, 272 );
   rmInput.SetSize( 25, 25 );
   rmInput.SetSkin( "Jack Round Mint Ring" );

   wmInput = new VoltageAudioJack( "WM Input", "WM Input", this, JackType.JackType_AudioInput );
   AddComponent( wmInput );
   wmInput.SetWantsMouseNotifications( false );
   wmInput.SetPosition( 85, 272 );
   wmInput.SetSize( 25, 25 );
   wmInput.SetSkin( "Jack Round Mint Ring" );

   audioOutL = new VoltageAudioJack( "outL", "Audio Out L", this, JackType.JackType_AudioOutput );
   AddComponent( audioOutL );
   audioOutL.SetWantsMouseNotifications( false );
   audioOutL.SetPosition( 26, 314 );
   audioOutL.SetSize( 37, 37 );
   audioOutL.SetSkin( "Jack Straight" );

   audioOutR = new VoltageAudioJack( "outR", "Audio Out R", this, JackType.JackType_AudioOutput );
   AddComponent( audioOutR );
   audioOutR.SetWantsMouseNotifications( false );
   audioOutR.SetPosition( 66, 314 );
   audioOutR.SetSize( 37, 37 );
   audioOutR.SetSkin( "Jack Straight" );

   wmModAmount = new VoltageKnob( "Wet Mix Mod Amount", "Wet-Mix Mod Amount", this, 0.00, 1.00, 0.00 );
   AddComponent( wmModAmount );
   wmModAmount.SetWantsMouseNotifications( false );
   wmModAmount.SetPosition( 80, 234 );
   wmModAmount.SetSize( 35, 35 );
   wmModAmount.SetSkin( "Knurled Plastic Mint" );
   wmModAmount.SetRingSkin( "Ramp White/Red" );
   wmModAmount.SetRange( 0.00, 1.00, 0.00, false, 0 );
   wmModAmount.SetKnobParams( 225, 135 );
   wmModAmount.DisplayValueInPercent( true );
   wmModAmount.SetKnobAdjustsRing( true );

   rModAmount = new VoltageKnob( "Rate Mod Amount", "Rate Mod Amount", this, 0.00, 1.00, 0.00 );
   AddComponent( rModAmount );
   rModAmount.SetWantsMouseNotifications( false );
   rModAmount.SetPosition( 14, 234 );
   rModAmount.SetSize( 35, 35 );
   rModAmount.SetSkin( "Knurled Plastic Mint" );
   rModAmount.SetRingSkin( "Ramp White/Red" );
   rModAmount.SetRange( 0.00, 1.00, 0.00, false, 0 );
   rModAmount.SetKnobParams( 225, 135 );
   rModAmount.DisplayValueInPercent( true );
   rModAmount.SetKnobAdjustsRing( true );

   lfoDepth = new VoltageKnob( "LFO Depth", "LFO Depth", this, 0, 1.0, .5 );
   AddComponent( lfoDepth );
   lfoDepth.SetWantsMouseNotifications( false );
   lfoDepth.SetPosition( 12, 101 );
   lfoDepth.SetSize( 39, 39 );
   lfoDepth.SetSkin( "Dial Mint" );
   lfoDepth.SetRange( 0, 1.0, .5, false, 0 );
   lfoDepth.SetKnobParams( 225, 135 );
   lfoDepth.DisplayValueInPercent( false );
   lfoDepth.SetKnobAdjustsRing( true );

   wetAmount = new VoltageKnob( "wetAmount", "Wet-Mix", this, 0, 1.0, .5 );
   AddComponent( wetAmount );
   wetAmount.SetWantsMouseNotifications( false );
   wetAmount.SetPosition( 78, 168 );
   wetAmount.SetSize( 39, 39 );
   wetAmount.SetSkin( "Dial Mint" );
   wetAmount.SetRange( 0, 1.0, .5, false, 0 );
   wetAmount.SetKnobParams( 225, 135 );
   wetAmount.DisplayValueInPercent( true );
   wetAmount.SetKnobAdjustsRing( true );

   lfoRate = new VoltageKnob( "lfoRate", "LFO Rate", this, 0, 1.0, .5 );
   AddComponent( lfoRate );
   lfoRate.SetWantsMouseNotifications( false );
   lfoRate.SetPosition( 12, 168 );
   lfoRate.SetSize( 39, 39 );
   lfoRate.SetSkin( "Dial Mint" );
   lfoRate.SetRange( 0, 1.0, .5, false, 0 );
   lfoRate.SetKnobParams( 225, 135 );
   lfoRate.DisplayValueInPercent( false );
   lfoRate.SetKnobAdjustsRing( true );

   feedback = new VoltageKnob( "Feedback", "Feedback", this, 0.00, 1.00, 0.00 );
   AddComponent( feedback );
   feedback.SetWantsMouseNotifications( false );
   feedback.SetPosition( 78, 101 );
   feedback.SetSize( 39, 39 );
   feedback.SetSkin( "Dial Mint" );
   feedback.SetRange( 0.00, 1.00, 0.00, false, 0 );
   feedback.SetKnobParams( 225, 135 );
   feedback.DisplayValueInPercent( true );
   feedback.SetKnobAdjustsRing( true );

   label00 = new VoltageLabel( "label00", "label00", this, "L (M)" );
   AddComponent( label00 );
   label00.SetWantsMouseNotifications( false );
   label00.SetPosition( 5, 70 );
   label00.SetSize( 53, 19 );
   label00.SetEditable( false, false );
   label00.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   label00.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   label00.SetColor( new Color( 255, 255, 255, 255 ) );
   label00.SetBkColor( new Color( 65, 65, 65, 63 ) );
   label00.SetBorderColor( new Color( 141, 205, 208, 255 ) );
   label00.SetBorderSize( 1 );
   label00.SetMultiLineEdit( false );
   label00.SetIsNumberEditor( false );
   label00.SetNumberEditorRange( 0, 100 );
   label00.SetNumberEditorInterval( 1 );
   label00.SetNumberEditorUsesMouseWheel( false );
   label00.SetHasCustomTextHoverColor( false );
   label00.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   label00.SetFont( "Comic Sans MS", 14, false, false );

   label01 = new VoltageLabel( "label01", "label01", this, "R" );
   AddComponent( label01 );
   label01.SetWantsMouseNotifications( false );
   label01.SetPosition( 71, 70 );
   label01.SetSize( 53, 19 );
   label01.SetEditable( false, false );
   label01.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   label01.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   label01.SetColor( new Color( 255, 255, 255, 255 ) );
   label01.SetBkColor( new Color( 65, 65, 65, 63 ) );
   label01.SetBorderColor( new Color( 141, 205, 208, 255 ) );
   label01.SetBorderSize( 1 );
   label01.SetMultiLineEdit( false );
   label01.SetIsNumberEditor( false );
   label01.SetNumberEditorRange( 0, 100 );
   label01.SetNumberEditorInterval( 1 );
   label01.SetNumberEditorUsesMouseWheel( false );
   label01.SetHasCustomTextHoverColor( false );
   label01.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   label01.SetFont( "Comic Sans MS", 14, false, false );

   label03 = new VoltageLabel( "label03", "label03", this, "Depth" );
   AddComponent( label03 );
   label03.SetWantsMouseNotifications( false );
   label03.SetPosition( 5, 142 );
   label03.SetSize( 53, 19 );
   label03.SetEditable( false, false );
   label03.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   label03.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   label03.SetColor( new Color( 255, 255, 255, 255 ) );
   label03.SetBkColor( new Color( 65, 65, 65, 63 ) );
   label03.SetBorderColor( new Color( 141, 205, 208, 255 ) );
   label03.SetBorderSize( 1 );
   label03.SetMultiLineEdit( false );
   label03.SetIsNumberEditor( false );
   label03.SetNumberEditorRange( 0, 100 );
   label03.SetNumberEditorInterval( 1 );
   label03.SetNumberEditorUsesMouseWheel( false );
   label03.SetHasCustomTextHoverColor( false );
   label03.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   label03.SetFont( "Comic Sans MS", 14, false, false );

   label04 = new VoltageLabel( "label04", "label04", this, "Feedback" );
   AddComponent( label04 );
   label04.SetWantsMouseNotifications( false );
   label04.SetPosition( 71, 142 );
   label04.SetSize( 53, 19 );
   label04.SetEditable( false, false );
   label04.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   label04.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   label04.SetColor( new Color( 255, 255, 255, 255 ) );
   label04.SetBkColor( new Color( 65, 65, 65, 63 ) );
   label04.SetBorderColor( new Color( 141, 205, 208, 255 ) );
   label04.SetBorderSize( 1 );
   label04.SetMultiLineEdit( false );
   label04.SetIsNumberEditor( false );
   label04.SetNumberEditorRange( 0, 100 );
   label04.SetNumberEditorInterval( 1 );
   label04.SetNumberEditorUsesMouseWheel( false );
   label04.SetHasCustomTextHoverColor( false );
   label04.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   label04.SetFont( "Comic Sans MS", 14, false, false );

   label05 = new VoltageLabel( "label05", "label05", this, "Rate" );
   AddComponent( label05 );
   label05.SetWantsMouseNotifications( false );
   label05.SetPosition( 5, 209 );
   label05.SetSize( 53, 19 );
   label05.SetEditable( false, false );
   label05.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   label05.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   label05.SetColor( new Color( 255, 255, 255, 255 ) );
   label05.SetBkColor( new Color( 65, 65, 65, 63 ) );
   label05.SetBorderColor( new Color( 141, 205, 208, 255 ) );
   label05.SetBorderSize( 1 );
   label05.SetMultiLineEdit( false );
   label05.SetIsNumberEditor( false );
   label05.SetNumberEditorRange( 0, 100 );
   label05.SetNumberEditorInterval( 1 );
   label05.SetNumberEditorUsesMouseWheel( false );
   label05.SetHasCustomTextHoverColor( false );
   label05.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   label05.SetFont( "Comic Sans MS", 14, false, false );

   label06 = new VoltageLabel( "label06", "label06", this, "Wet-Mix" );
   AddComponent( label06 );
   label06.SetWantsMouseNotifications( false );
   label06.SetPosition( 71, 209 );
   label06.SetSize( 53, 19 );
   label06.SetEditable( false, false );
   label06.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   label06.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   label06.SetColor( new Color( 255, 255, 255, 255 ) );
   label06.SetBkColor( new Color( 65, 65, 65, 63 ) );
   label06.SetBorderColor( new Color( 141, 205, 208, 255 ) );
   label06.SetBorderSize( 1 );
   label06.SetMultiLineEdit( false );
   label06.SetIsNumberEditor( false );
   label06.SetNumberEditorRange( 0, 100 );
   label06.SetNumberEditorInterval( 1 );
   label06.SetNumberEditorUsesMouseWheel( false );
   label06.SetHasCustomTextHoverColor( false );
   label06.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   label06.SetFont( "Comic Sans MS", 14, false, false );

   label07 = new VoltageLabel( "label07", "label07", this, "L" );
   AddComponent( label07 );
   label07.SetWantsMouseNotifications( false );
   label07.SetPosition( 6, 310 );
   label07.SetSize( 15, 43 );
   label07.SetEditable( false, false );
   label07.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   label07.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   label07.SetColor( new Color( 255, 255, 255, 255 ) );
   label07.SetBkColor( new Color( 65, 65, 65, 63 ) );
   label07.SetBorderColor( new Color( 141, 46, 208, 191 ) );
   label07.SetBorderSize( 1 );
   label07.SetMultiLineEdit( false );
   label07.SetIsNumberEditor( false );
   label07.SetNumberEditorRange( 0, 100 );
   label07.SetNumberEditorInterval( 1 );
   label07.SetNumberEditorUsesMouseWheel( false );
   label07.SetHasCustomTextHoverColor( false );
   label07.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   label07.SetFont( "Comic Sans MS", 14, false, false );

   label08 = new VoltageLabel( "label08", "label08", this, "R" );
   AddComponent( label08 );
   label08.SetWantsMouseNotifications( false );
   label08.SetPosition( 108, 310 );
   label08.SetSize( 15, 43 );
   label08.SetEditable( false, false );
   label08.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   label08.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   label08.SetColor( new Color( 255, 255, 255, 255 ) );
   label08.SetBkColor( new Color( 65, 65, 65, 63 ) );
   label08.SetBorderColor( new Color( 141, 46, 208, 191 ) );
   label08.SetBorderSize( 1 );
   label08.SetMultiLineEdit( false );
   label08.SetIsNumberEditor( false );
   label08.SetNumberEditorRange( 0, 100 );
   label08.SetNumberEditorInterval( 1 );
   label08.SetNumberEditorUsesMouseWheel( false );
   label08.SetHasCustomTextHoverColor( false );
   label08.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   label08.SetFont( "Comic Sans MS", 14, false, false );

   moduleLabel = new VoltageLabel( "Module Label", "Module Label", this, "Crystalline Chorus" );
   AddComponent( moduleLabel );
   moduleLabel.SetWantsMouseNotifications( false );
   moduleLabel.SetPosition( 2, 2 );
   moduleLabel.SetSize( 125, 25 );
   moduleLabel.SetEditable( false, false );
   moduleLabel.SetJustificationFlags( VoltageLabel.Justification.HorizCentered );
   moduleLabel.SetJustificationFlags( VoltageLabel.Justification.VertCentered );
   moduleLabel.SetColor( new Color( 255, 255, 255, 255 ) );
   moduleLabel.SetBkColor( new Color( 172, 180, 94, 57 ) );
   moduleLabel.SetBorderColor( new Color( 206, 46, 208, 191 ) );
   moduleLabel.SetBorderSize( 1 );
   moduleLabel.SetMultiLineEdit( false );
   moduleLabel.SetIsNumberEditor( false );
   moduleLabel.SetNumberEditorRange( 0, 100 );
   moduleLabel.SetNumberEditorInterval( 1 );
   moduleLabel.SetNumberEditorUsesMouseWheel( false );
   moduleLabel.SetHasCustomTextHoverColor( false );
   moduleLabel.SetTextHoverColor( new Color( 0, 0, 0, 255 ) );
   moduleLabel.SetFont( "Trebuchet", 14, true, false );

   line0 = new VoltageLine( "line0", "line0", this );
   AddComponent( line0 );
   line0.SetWantsMouseNotifications( false );
   line0.SetLineColor( new Color( 141, 205, 208, 127 ) );
   line0.SetLineWidth( (float)1 );
   line0.SetStartPosition( 8, 234 );
   line0.SetEndPosition( 8, 297 );
   line0.SetHasArrow( false );
   line0.SetArrowWidth( (float)8 );
   line0.SetArrowLength( (float)12 );

   line1 = new VoltageLine( "line1", "line1", this );
   AddComponent( line1 );
   line1.SetWantsMouseNotifications( false );
   line1.SetLineColor( new Color( 141, 205, 208, 127 ) );
   line1.SetLineWidth( (float)1 );
   line1.SetStartPosition( 55, 234 );
   line1.SetEndPosition( 55, 297 );
   line1.SetHasArrow( false );
   line1.SetArrowWidth( (float)8 );
   line1.SetArrowLength( (float)12 );

   line2 = new VoltageLine( "line2", "line2", this );
   AddComponent( line2 );
   line2.SetWantsMouseNotifications( false );
   line2.SetLineColor( new Color( 141, 205, 208, 127 ) );
   line2.SetLineWidth( (float)1 );
   line2.SetStartPosition( 74, 234 );
   line2.SetEndPosition( 74, 297 );
   line2.SetHasArrow( false );
   line2.SetArrowWidth( (float)8 );
   line2.SetArrowLength( (float)12 );
}



//-------------------------------------------------------------------------------
//  public void Initialize()

//  Initialize will get called shortly after your module's constructor runs. You can use it to
//  do any initialization that the auto-generated code doesn't handle.
//-------------------------------------------------------------------------------
@Override
public void Initialize()
{
   //[user-Initialize]   Add your own initialization code here

   Chorus = new FilteredChorus(Values.SampleRate);

   // StartGuiUpdateTimer(); 

   //[/user-Initialize]
}


//-------------------------------------------------------------------------------
//  public void Destroy()

//  Destroy will get called just before your module gets deleted. You can use it to perform any
//  cleanup that's not handled automatically by Java.
//-------------------------------------------------------------------------------
@Override
public void Destroy()
{
   super.Destroy();
   //[user-Destroy]   Add your own module-getting-deleted code here



   //[/user-Destroy]
}


//-------------------------------------------------------------------------------
//  public boolean Notify( VoltageComponent component, ModuleNotifications notification, double doubleValue, long longValue, int x, int y, Object object )

//  Notify will get called when various events occur - control values changing, timers firing, etc.
//-------------------------------------------------------------------------------
@Override
public boolean Notify( VoltageComponent component, ModuleNotifications notification, double doubleValue, long longValue, int x, int y, Object object )
{
   //[user-Notify]   Add your own notification handling code between this line and the notify-close comment

   switch( notification )
   {
      case Knob_Changed:   // doubleValue is the new VoltageKnob value
      {
         if (component == lfoDepth)
         {
            setDepth(doubleValue);
         }
         else if (component == feedback)
         {
            setFeedback(doubleValue);
         }
         break;
      }
      
      case GUI_Update_Timer:   // Called every 50ms (by default) if turned on
      {
         // moduleLabel.SetText("->" + profVal);
         break;
      }
   }


   return true;
   //[/user-Notify]
}


//-------------------------------------------------------------------------------
//  public void ProcessSample()

//  ProcessSample is called once per sample. Usually it's where you read
//  from input jacks, process audio, and write it to your output jacks.
//  Since ProcesssSample gets called 48,000 times per second, offload CPU-intensive operations
//  to other threads when possible and avoid calling native functions.
//-------------------------------------------------------------------------------
@Override
public void ProcessSample()
{
   //[user-ProcessSample]   Add your own process-sampling code here
      
   // long startTime = System.nanoTime();

   double inL;
   double inR;

   if (!audioInR.IsConnected())
   {
      inL = inR = audioInL.GetValue();
   }
   else
   {
      inL = audioInL.GetValue();
      inR = audioInR.GetValue();
   }

   double ratemod = oned5 * rmInput.GetValue() * rModAmount.GetValue();
   double _rate = Math.max(0.0f, Math.min(1.0f, lfoRate.GetValue() + ratemod));    
   Chorus.LFORate = (float) asLFOHertz(_rate);
   
   double wetmod = oned5 * wmInput.GetValue() * wmModAmount.GetValue();
   double _wetmix = Math.max(0.0f, Math.min(1.0f, wetAmount.GetValue() + wetmod));    
   Chorus.pWetAmount = (float) _wetmix;
   
   samples[0] = inL;
   samples[1] = inR;

   Chorus.process(samples, 1);
   
   audioOutL.SetValue(samples[0]);
   audioOutR.SetValue(samples[1]);
                     
   // long stopTime = System.nanoTime();
   // long newProfVal = stopTime - startTime;
   // profVal = (long) (newProfVal * 0.0001 + profVal * 0.9999);

   //[/user-ProcessSample]
}


//-------------------------------------------------------------------------------
//  public void ProcessBypassedSample()

//  ProcessBypassedSample gets called instead of ProcessSample when you've checked the "Can Be Bypassed" box
//  and a user has bypassed your module. If your module processes data from input jacks and then sends it to
//  output jack(s), make ProcessBypassedSample just send the data from the input jacks to the output jacks without
//  processing it.
//-------------------------------------------------------------------------------
@Override
public void ProcessBypassedSample()
{
   //[user-ProcessBypassedSample]   Add your own code here

   double inL;
   double inR;

   if (!audioInR.IsConnected())
   {
      inL = inR = audioInL.GetValue();
   }
   else
   {
      inL = audioInL.GetValue();
      inR = audioInR.GetValue();
   }
   
   samples[0] = inL;
   samples[1] = inR;
   
   audioOutL.SetValue(samples[0]);
   audioOutR.SetValue(samples[1]);

   //[/user-ProcessBypassedSample]
}


//-------------------------------------------------------------------------------
//  public String GetTooltipText( VoltageComponent component )

//  Gets called when a tooltip is about to display for a control. Override it if
//  you want to change what the tooltip displays - if you want a knob to work in logarithmic fashion,
//  for instance, you can translate the knob's current value to a log-based string and display it here.
//-------------------------------------------------------------------------------
@Override
public String GetTooltipText( VoltageComponent component )
{
   //[user-GetTooltipText]   Add your own code here

   // The filter cutoff knob has a range of 0 to 1.0.
   // We want the tooltip to show the cutoff value in Hz,
   // so we'll multiple its current value by 20,000
   // so the range of 0 to 1.0 becomes a range of 0 to 20,000 Hz.   
   if (component == lfoRate)
   {
      return String.format("%.1f Hz", asLFOHertz(lfoRate.GetValue()));
   }

   return super.GetTooltipText( component );
   //[/user-GetTooltipText]
}


//-------------------------------------------------------------------------------
//  public void EditComponentValue( VoltageComponent component, double newValue, String newText )

//  Gets called after a user clicks on a tooltip and types in a new value for a control. Override this if
//  you've changed the default tooltip display (translating a linear value to logarithmic, for instance)
//  in GetTooltipText().
//-------------------------------------------------------------------------------
@Override
public void EditComponentValue( VoltageComponent component, double newValue, String newText )
{
   //[user-EditComponentValue]   Add your own code here

   if (component == lfoRate)
   {
      // If the user types in a value in Hz,
      // we need to map it to a value in the range
      // of 0 to 1.0.

      newValue = newValue - 0.2f;
      newValue = newValue / (10.0f - 0.2f);
      
      if (newValue > 1.0)
         newValue = 1.0;
      else if (newValue < 0)
         newValue = 0;         
   }
   
   //[/user-EditComponentValue]
   super.EditComponentValue( component, newValue, newText );
}


//-------------------------------------------------------------------------------
//  public void OnUndoRedo( String undoType, double newValue, Object optionalObject )

//  If you've created custom undo events via calls to CreateUndoEvent, you'll need to
//  process them in this function when they get triggered by undo/redo actions.
//-------------------------------------------------------------------------------
@Override
public void OnUndoRedo( String undoType, double newValue, Object optionalObject )
{
   //[user-OnUndoRedo]   Add your own code here

   // There's no need to write any custom undo code for
   // this module

   //[/user-OnUndoRedo]
}


//-------------------------------------------------------------------------------
//  public byte[] GetStateInformation()

//  Gets called when the module's state gets saved, typically when the user saves a preset with
//  this module in it. Voltage Modular will automatically save the states of knobs, sliders, etc.,
//  but if you have any custom state information you need to save, return it from this function.
//-------------------------------------------------------------------------------
@Override
public byte[] GetStateInformation()
{
   //[user-GetStateInformation]   Add your own code here

   // There's no need to store any additional state information with
   // this module

   return null;
   //[/user-GetStateInformation]
}


//-------------------------------------------------------------------------------
//  public void SetStateInformation(byte[] stateInfo)

//  Gets called when this module's state is getting restored, typically when a user opens a preset with
//  this module in it. The stateInfo parameter will contain whatever custom data you stored in GetStateInformation().
//-------------------------------------------------------------------------------
@Override
public void SetStateInformation(byte[] stateInfo)
{
   //[user-SetStateInformation]   Add your own code here



   //[/user-SetStateInformation]
}


//-------------------------------------------------------------------------------
//  public byte[] GetStateInformationForVariations()

//  Gets called when a user saves a variation with this module in it.
//  Voltage Modular will automatically save the states of knobs, sliders, etc.,
//  but if you have any custom state information you need to save, return it from this function.
//-------------------------------------------------------------------------------
@Override
public byte[] GetStateInformationForVariations()
{
   //[user-GetStateInformationForVariations]   Add your own code here



   return GetStateInformation();
   //[/user-GetStateInformationForVariations]
}


//-------------------------------------------------------------------------------
//  public void SetStateInformationForVariations(byte[] stateInfo)

//  Gets called when a user loads a variation with this module in it.
//  The stateInfo parameter will contain whatever custom data you stored in GetStateInformationForVariations().
//-------------------------------------------------------------------------------
@Override
public void SetStateInformationForVariations(byte[] stateInfo)
{
   //[user-SetStateInformationForVariations]   Add your own code here
   SetStateInformation(stateInfo);



   //[/user-SetStateInformationForVariations]
}


// Auto-generated variables
private VoltageLine line2;
private VoltageLine line1;
private VoltageLine line0;
private VoltageLabel moduleLabel;
private VoltageLabel label08;
private VoltageLabel label07;
private VoltageLabel label06;
private VoltageLabel label05;
private VoltageLabel label04;
private VoltageLabel label03;
private VoltageLabel label01;
private VoltageLabel label00;
private VoltageKnob feedback;
private VoltageKnob lfoRate;
private VoltageKnob wetAmount;
private VoltageKnob lfoDepth;
private VoltageKnob rModAmount;
private VoltageKnob wmModAmount;
private VoltageAudioJack audioOutR;
private VoltageAudioJack audioOutL;
private VoltageAudioJack wmInput;
private VoltageAudioJack rmInput;
private VoltageAudioJack audioInR;
private VoltageAudioJack audioInL;
private VoltageRectangle rectangle3;
private VoltageRectangle rectangle5;
private VoltageLine line3;
private VoltageRectangle rectangle4;
private VoltageRectangle rectangle0;


//[user-code-and-variables]    Add your own variables and functions here

long profVal = 0L;

final float oned5 = 1.0f / 5.0f;

private FilteredChorus Chorus;

private void setDepth(double newDepth)
{
   Chorus.depth_ = (float) (0.05f + newDepth * 0.95f);
}

private void setFeedback(double newFeedback)
{
   Chorus.feedback_ = (float) newFeedback;
}

private float lfoHertz = 50.0f;

private double asLFOHertz(double val)
{
   return 0.2f + (10.0f - 0.2f) * val;
}


/*
class VorlageFilterchorus : public Plugin
{
    private:
    IIR3rd Filter[4];

	protected:
    int Filtertyp;
    
    VorlageChorusDelay Delay1;
    VorlageChorusDelay Delay2;
    VorlageChorusDelay Delay3;
    VorlageChorusDelay Delay4;
    float   aGain, aNassanteil;
    float   nGain, nNassanteil;
    double  LFOPhase;
    float   LFORate;
    double  Tiefe;
    double  Feedback;
    double  lastout1, lastout2, lastout3, lastout4;
    
    StatischesDelay* sd1;
    StatischesDelay* sd2;
    StatischesDelay* sd3;
    StatischesDelay* sd4;

    public:
    VorlageFilterchorus(Plugininfo* pi) : Plugin(pi) { sd1 = sd2 = sd3 = sd4 = NULL; };
    VorlageFilterchorus(int);
    virtual ~VorlageFilterchorus();

    void modifiziere_StereoDoubles(double*, int);

    virtual void parametriere() {};
    virtual void fluten() {};
    virtual void ticken(int) {};
};
*/

private double[] samples = new double[2];

/*

129 --> 64.5

L mid x : 32
R mid x : 96

2 | 127

*/


//[/user-code-and-variables]
}

 