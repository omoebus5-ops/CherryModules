package com.makemoremoney.filteredchorusclass;

import com.makemoremoney.vibratodoubleclass.*;
import com.makemoremoney.staticdelaydoubleclass.*; 

public class FilteredChorus // QuadChorus mit IIR-Filter
{
   // Filter type: Band Pass
   // Filter model: Chebyshev
   // Filter order: 3
   // Sampling Frequency: 44 KHz
   // Fc1 and Fc2 Frequencies: 0.100000 KHz and 1.000000 KHz
   // Pass band Ripple: 1.000000 dB

   public double[] ChebyBP1_ACoef = 
      {
         0.00015702368646086111,
         0.00000000000000000000,
         -0.00047107105938258331,
         0.00000000000000000000,
         0.00047107105938258331,
         0.00000000000000000000,
         -0.00015702368646086111
      };

   public double[] ChebyBP1_BCoef = 
      {
         1.00000000000000000000,
         -5.85545717027246050000,
         14.30434154658446000000,
         -18.66123666590159000000,
         13.71228409682563900000,
         -5.38093801684966610000,
         0.88100621746892260000
      };

   // Filter type: Band Pass
   // Filter model: Chebyshev
   // Filter order: 3
   // Sampling Frequency: 44 KHz
   // Fc1 and Fc2 Frequencies: 1.000000 KHz and 2.000000 KHz
   // Pass band Ripple: 1.000000 dB

   public double[] ChebyBP2_ACoef = 
      {
         0.00025428016041352617,
         0.00000000000000000000,
         -0.00076284048124057851,
         0.00000000000000000000,
         0.00076284048124057851,
         0.00000000000000000000,
         -0.00025428016041352617
      };

   public double[] ChebyBP2_BCoef = 
      {
         1.00000000000000000000,
         -5.72617591863989350000,
         13.79097949383227700000,
         -17.87867452691055100000,
         13.15815403238760700000,
         -5.21292227406033870000,
         0.86870101112044218000
      };

   // Filter type: Band Pass
   // Filter model: Chebyshev
   // Filter order: 3
   // Sampling Frequency: 44 KHz
   // Fc1 and Fc2 Frequencies: 2.000000 KHz and 3.000000 KHz
   // Pass band Ripple: 1.000000 dB

   public double[] ChebyBP3_ACoef = 
      {
         0.00019545193401529132,
         0.00000000000000000000,
         -0.00058635580204587394,
         0.00000000000000000000,
         0.00058635580204587394,
         0.00000000000000000000,
         -0.00019545193401529132
      };

   public double[] ChebyBP3_BCoef = 
      {
         1.00000000000000000000,
         -5.49169316193968360000,
         12.91284362745122000000,
         -16.60911696665679600000,
         12.32035785507505600000,
         -4.99945688234604460000,
         0.86870101111038789000
      };

   // Filter type: Band Pass
   // Filter model: Chebyshev
   // Filter order: 3
   // Sampling Frequency: 44 KHz
   // Fc1 and Fc2 Frequencies: 3.000000 KHz and 4.000000 KHz
   // Pass band Ripple: 1.000000 dB

   public double[] ChebyBP4_ACoef = 
      {
         0.00018295316901596794,
         0.00000000000000000000,
         -0.00054885950704790384,
         0.00000000000000000000,
         0.00054885950704790384,
         0.00000000000000000000,
         -0.00018295316901596794
      };
         
   public double[] ChebyBP4_BCoef = 
      {
         1.00000000000000000000,
         -5.14592094434325100000,
         11.68491036377072400000,
         -14.85915627268169800000,
         11.14883322697505900000,
         -4.68467722474211090000,
         0.86870101109935283000
      };

   public class IIR3rd
   {
   
      private double[] x = new double[10]; 
      private double[] y = new double[10]; 

      public IIR3rd()
      {
         for (int i = 0; i < 10; i++) 
         {
            x[i] = y[i] = 0.0f;
         }
      }    

      double process(double NewSample, double[] ACoef, double[] BCoef)
      {
         for (int n = 6; n > 0; n--) 
         {
            x[n] = x[n - 1];
            y[n] = y[n - 1];
         }
         x[0] = NewSample;
         y[0] = ACoef[0] * x[0];
         for (int n = 1; n <= 6; n++) 
         {
            y[n] += ACoef[n] * x[n] - BCoef[n] * y[n];
         }
         return y[0];
      }
   }

	public FilteredChorus(double sr)
	{
		Samplerate = sr;
    	aGain = nGain = 1.0f; 
    	aWetAmount = nWetAmount = 0.5f;
    	LFOPhase = 0.0f;
    	LFORate = 1000;
    	lastout1 = lastout2 = lastout3 = lastout4 = 0.0f;
    	
    	depth_ = 0.5f;
    	feedback_ = 0.15f;

      iir1 = new IIR3rd();
      iir2 = new IIR3rd();
      iir3 = new IIR3rd();
      iir4 = new IIR3rd();
    	
    	Delay1 = new VibratoDouble();
    	Delay2 = new VibratoDouble();
    	Delay3 = new VibratoDouble();
    	Delay4 = new VibratoDouble();
    	
      sd1 = new StaticDelayDouble(1811, Samplerate);
      sd2 = new StaticDelayDouble(1823, Samplerate);
      sd3 = new StaticDelayDouble(1831, Samplerate);
      sd4 = new StaticDelayDouble(1847, Samplerate);
   }

	private double pseudosinus_asym(double x)
	{
		x *= x; 
		x -= 1.0;
		x *= x;
		return x;
	}

	public void process(double[] samples, int len)
	{
		float nnWetAmount = pWetAmount;
		float nWetAmountDelta = Math.max(-0.0125f, Math.min(0.0125f, nnWetAmount - aWetAmount));
		nWetAmount += nWetAmountDelta;
	
		int basedelay     	= (Delay1.CHORUSBUFFERLENGTH) >> 2;
		float _base        	= basedelay * depth_;
		float _variable     = _base * 0.9f;

		float _an = aWetAmount;
		float _dn = (nWetAmount) - _an;
		float _nslide = _dn / (float) len;
		
		float _lfoInc = 2.0f * (LFORate / (float) Samplerate);

		final float Phaseoffset = 1.0f / 4.0f;	
	
	   float FBplus = feedback_ * 1.92f; 
      float FBminus = 1.0f - (feedback_ * 0.5f);
      float _ag = aGain * 2.0f;
      float _ng = nGain * 2.0f;
      float _dg = _ng - _ag;
      float _gslide = _dg / (float) len;

	   double sampleL = samples[0];
      double sampleR = samples[1]; 
      
      double SampleLR = sampleL * 0.12f + sampleR * 0.88f;
      double SampleRL = sampleR * 0.12f + sampleL * 0.88f;

      double d = LFOPhase;
      Delay1.set_Delay_filtered(_base + pseudosinus_asym(d) * _variable);
      d += Phaseoffset; if (d > 1.0) d -= 2.0;
      Delay2.set_Delay_filtered(_base + pseudosinus_asym(d) * _variable);
      d += Phaseoffset; if (d > 1.0) d -= 2.0;
      Delay3.set_Delay_filtered(_base + pseudosinus_asym(d) * _variable);
      d += Phaseoffset; if (d > 1.0) d -= 2.0;
      Delay4.set_Delay_filtered(_base + pseudosinus_asym(d) * _variable);

		LFOPhase += _lfoInc; while (LFOPhase > 1.0) LFOPhase -= 2.0;

    	double sLR = SampleLR * FBminus;
    	double sRL = SampleRL * FBminus;

      lastout1 = Delay1.processSampleCubic
                ((1.0f / 0.000314f) *
                        sd1.Allpass(iir1.process(sLR + lastout1 * FBplus,
                           ChebyBP1_ACoef, ChebyBP1_BCoef)));
    	lastout2 = Delay2.processSampleCubic
                ((1.0f / 0.000509f) *
                        sd2.Allpass(iir2.process(sRL + lastout2 * FBplus,
                           ChebyBP2_ACoef, ChebyBP2_BCoef)));
    	lastout3 = Delay3.processSampleCubic
                ((1.0f / 0.000391f) *
                        sd3.Allpass(iir3.process(sLR + lastout3 * FBplus,
                           ChebyBP3_ACoef, ChebyBP3_BCoef)));
    	lastout4 = Delay4.processSampleCubic
                ((1.0f / 0.000366f) *
                        sd4.Allpass(iir4.process(sRL + lastout4 * FBplus,
                           ChebyBP4_ACoef, ChebyBP4_BCoef)));
      
      
		double outL = (lastout1 + lastout2 * 0.12f + lastout3 * 0.88f) * _an;
		double outR = (lastout2 * 0.88f + lastout3 * 0.12f + lastout4) * _an;
		float _t = 1.0f - _an;
		samples[0] = _ag * (outL + sampleL * _t);
		samples[1] = _ag * (outR + sampleR * _t);
		_an += _nslide;
		_ag += _gslide;

 		aWetAmount = nWetAmount;
    	aGain = nGain;

	}
	
	private double Samplerate;

	private float aGain, aWetAmount;
   private float nGain, nWetAmount;
   
   public float pWetAmount;

	private double  LFOPhase;
	private double  lastout1, lastout2, lastout3, lastout4;
	
   public float   LFORate;
   public float	depth_;
   public float	feedback_;
	
	private IIR3rd iir1;
	private IIR3rd iir2;
	private IIR3rd iir3;
	private IIR3rd iir4;
	
	private VibratoDouble Delay1;
	private VibratoDouble Delay2;
	private VibratoDouble Delay3;
	private VibratoDouble Delay4;
	
   private StaticDelayDouble sd1;
   private StaticDelayDouble sd2;
   private StaticDelayDouble sd3;
   private StaticDelayDouble sd4;
}

/*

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

VorlageFilterchorus::VorlageFilterchorus(int sr) : Plugin(sr) // Harmonischer Chorus mit IIR-Filter
{
    aGain = nGain = 0.0f; aNassanteil = nNassanteil = 0.0f;
    LFOPhase = 0.0f;
    LFORate = 1000;
    lastout1 = lastout2 = lastout3 = lastout4 = 0.0f;
    sd1 = new StatischesDelay(149, Samplerate);
    sd2 = new StatischesDelay(151, Samplerate);
    sd3 = new StatischesDelay(157, Samplerate);
    sd4 = new StatischesDelay(163, Samplerate);
};

VorlageFilterchorus::~VorlageFilterchorus()
{
    if (sd1) delete sd1;
    if (sd2) delete sd2;
    if (sd3) delete sd3;
    if (sd4) delete sd4;
};

void VorlageFilterchorus::modifiziere_StereoDoubles(double* Quellpuffer, int Sampleanzahl)
{
	this->parametriere();
	
    double* Lesezeiger      = Quellpuffer;
    double* Schreibzeiger   = Quellpuffer;

    int Basisdelay      = (CHORUSPUFFERLAENGE) >> 2;
    float _basis        = Basisdelay * Tiefe;
    float _variabel     = _basis * 0.9f;

    float _an = aNassanteil * 0.5f;
    float _dn = (nNassanteil * 0.5f) - _an;
    float _nslide = _dn / (double) Sampleanzahl;
    float _lfoInc = 2.0f * (LFORate / (double) Samplerate);

    float Phasenoffset = 1.0 / 4.0;
    
    if (Filtertyp == 0)
    {
        float FBpluspol = Feedback * 1.92f; 
        float FBminuspol = 1.0f - (Feedback * 0.5f);
        float _ag = aGain * 2.0f;
        float _ng = nGain * 2.0f;
        float _dg = _ng - _ag;
        float _gslide = _dg / (double) Sampleanzahl;

        for (int i = 0; i < Sampleanzahl; i++)
        {
            double SampleL = *Lesezeiger++;
            double SampleR = *Lesezeiger++; 
            double SampleLR = (SampleL + SampleR) * 0.5f;

            double d = LFOPhase;
            Delay1.setze_Delay_gefiltert(_basis + pseudosinus_asym(d) * _variabel);
            d += Phasenoffset; if (d > 1.0) d -= 2.0;
            Delay2.setze_Delay_gefiltert(_basis + pseudosinus_asym(d) * _variabel);
            d += Phasenoffset; if (d > 1.0) d -= 2.0;
            Delay3.setze_Delay_gefiltert(_basis + pseudosinus_asym(d) * _variabel);
            d += Phasenoffset; if (d > 1.0) d -= 2.0;
            Delay4.setze_Delay_gefiltert(_basis + pseudosinus_asym(d) * _variabel);

            LFOPhase += _lfoInc; while (LFOPhase > 1.0) LFOPhase -= 2.0;

            double s = SampleLR * FBminuspol;

            lastout1 = Delay1.prozessiereSampleKubisch
                ((1.0f / 0.000314f) *
                        sd1->Allpass(Filter[0].prozessiere(s + lastout1 * FBpluspol,
                           ChebyBP1_ACoef, ChebyBP1_BCoef)));
            lastout2 = Delay2.prozessiereSampleKubisch
                ((1.0f / 0.000509f) *
                        sd2->Allpass(Filter[1].prozessiere(s + lastout2 * FBpluspol,
                           ChebyBP2_ACoef, ChebyBP2_BCoef)));
            lastout3 = Delay3.prozessiereSampleKubisch
                ((1.0f / 0.000391f) *
                        sd3->Allpass(Filter[2].prozessiere(s + lastout3 * FBpluspol,
                           ChebyBP3_ACoef, ChebyBP3_BCoef)));
            lastout4 = Delay4.prozessiereSampleKubisch
                ((1.0f / 0.000366f) *
                        sd4->Allpass(Filter[3].prozessiere(s + lastout4 * FBpluspol,
                           ChebyBP4_ACoef, ChebyBP4_BCoef)));

            double AusgabeL = (lastout1 + lastout2 * 0.33f + lastout3 * 0.66f) * _an;
            double AusgabeR = (lastout2 * 0.66f + lastout3 * 0.33f + lastout4) * _an;
            float _t = fld1() - _an;
            *Schreibzeiger++ = _ag * (AusgabeL + SampleL * _t);
            *Schreibzeiger++ = _ag * (AusgabeR + SampleR * _t);
            _an += _nslide;
            _ag += _gslide;
        }
    }
    // else if (Filtertyp == 1)
    {
        float FBpluspol = Feedback * (3.0f * 0.66f); 
        float FBminuspol = 1.0f - (Feedback * 0.5f);
        float _g = Gain * 2.0f;

        for (int i = 0; i < Sampleanzahl; i++)
        {
            double SampleL = *Lesezeiger++;
            double SampleR = *Lesezeiger++; 
            double SampleLR = (SampleL + SampleR) * 0.5f;

            double d = LFOPhase;
            Delay1.setze_Delay_gefiltert(_basis + pseudosinus_asym(d) * _variabel);
            d += Phasenoffset; if (d > 1.0) d -= 2.0;
            Delay2.setze_Delay_gefiltert(_basis + pseudosinus_asym(d) * _variabel);
            d += Phasenoffset; if (d > 1.0) d -= 2.0;
            Delay3.setze_Delay_gefiltert(_basis + pseudosinus_asym(d) * _variabel);
            d += Phasenoffset; if (d > 1.0) d -= 2.0;
            Delay4.setze_Delay_gefiltert(_basis + pseudosinus_asym(d) * _variabel);

            LFOPhase += _lfoInc; if (LFOPhase > 1.0) LFOPhase -= 2.0;

            double s = SampleLR * FBminuspol;

            lastout1 = Delay1.prozessiereSampleKubisch
                ((1.0f / 1.869f) * 
                        sd1->Allpass(Filter[0].prozessiere(s + lastout1 * FBpluspol,
                           ChebyBS1_ACoef, ChebyBS1_BCoef)));
            lastout2 = Delay2.prozessiereSampleKubisch
                ((1.0f / 1.666f) * 
                        sd2->Allpass(Filter[1].prozessiere(s + lastout2 * FBpluspol,
                           ChebyBS4_ACoef, ChebyBS4_BCoef)));
            lastout3 = Delay3.prozessiereSampleKubisch
                ((1.0f / 1.642f) *
                        sd3->Allpass(Filter[2].prozessiere(s + lastout3 * FBpluspol,
                           ChebyBS3_ACoef, ChebyBS3_BCoef)));
            lastout4 = Delay4.prozessiereSampleKubisch
                ((1.0f / 1.661f) *
                        sd4->Allpass(Filter[3].prozessiere(s + lastout4 * FBpluspol,
                           ChebyBS2_ACoef, ChebyBS2_BCoef)));

            double AusgabeL = (lastout1 + lastout2 * 0.33f + lastout3 * 0.66f) * _n;
            double AusgabeR = (lastout2 * 0.66f + lastout3 * 0.33f + lastout4) * _n;
            *Schreibzeiger++ = _g * (AusgabeL + SampleL * _t);
            *Schreibzeiger++ = _g * (AusgabeR + SampleR * _t);
        }
    }
    else
    {
        float FBpluspol = Feedback * 1.95f;
        float FBminuspol = 1.0f - (Feedback * 0.5f);
        float _g = Gain * 2.0f;

        for (int i = 0; i < Sampleanzahl; i++)
        {
            double SampleL = *Lesezeiger++;
            double SampleR = *Lesezeiger++; 
            double SampleLR = (SampleL + SampleR) * 0.5f;

            double d = LFOPhase;
            Delay1.setze_Delay_gefiltert(_basis + pseudosinus_asym(d) * _variabel);
            d += Phasenoffset; if (d > 1.0) d -= 2.0;
            Delay2.setze_Delay_gefiltert(_basis + pseudosinus_asym(d) * _variabel);
            d += Phasenoffset; if (d > 1.0) d -= 2.0;
            Delay3.setze_Delay_gefiltert(_basis + pseudosinus_asym(d) * _variabel);
            d += Phasenoffset; if (d > 1.0) d -= 2.0;
            Delay4.setze_Delay_gefiltert(_basis + pseudosinus_asym(d) * _variabel);

            LFOPhase += _lfoInc; if (LFOPhase > 1.0) LFOPhase -= 2.0;

            double s = SampleLR * FBminuspol;

            lastout1 = Delay1.prozessiereSample((1.0f / 4.09009f) *
                sd1->Allpass(Filter[0].prozessiere(s + lastout4 * FBpluspol,
                           ChebyBS5_ACoef, ChebyBS5_BCoef)));
            lastout2 = Delay2.prozessiereSample((1.0f / 0.3949f) * 
                sd2->Allpass(Filter[1].prozessiere(s + lastout1 * FBpluspol,
                           ChebyBS6_ACoef, ChebyBS6_BCoef)));
            lastout3 = Delay3.prozessiereSample((1.0f / 0.2692f) *
                sd3->Allpass(Filter[2].prozessiere(s + lastout2 * FBpluspol,
                           ChebyBS7_ACoef, ChebyBS7_BCoef)));
            lastout4 = Delay4.prozessiereSample((1.0f / 0.1436f) *
                sd4->Allpass(Filter[3].prozessiere(s + lastout3 * FBpluspol,
                           ChebyBS8_ACoef, ChebyBS8_BCoef)));

            double AusgabeL = (lastout1 + lastout2 * 0.33f + lastout3 * 0.66f) * _n;
            double AusgabeR = (lastout2 * 0.66f + lastout3 * 0.33f + lastout4) * _n;
            *Schreibzeiger++ = _g * (AusgabeL + SampleL * _t);
            *Schreibzeiger++ = _g * (AusgabeR + SampleR * _t);
        }
    } //
    aNassanteil = nNassanteil;
    aGain = nGain;
};



*/

