\documentclass[conference]{IEEEtran}
\renewcommand{\baselinestretch}{0.98}
\IEEEoverridecommandlockouts
\renewcommand\IEEEkeywordsname{Keywords}


% The preceding line is only needed to identify funding in the first footnote. If that is unneeded, please comment it out.

\usepackage{cite}
\usepackage{amsmath,amssymb,amsfonts} %Mathematical Symbol,Equation
%\usepackage{algorithmic}
\usepackage{algpseudocode}
\usepackage[ruled,vlined]{algorithm2e}
% \usepackage{algorithm}
%\usepackage[options ]{algorithm2e} 
%\usepackage{algorithmic}
\usepackage[inkscapelatex=false]{svg}
\makeatletter
\newcounter{Method}
\newenvironment{Method}[1][htb]
  {\renewcommand{\algorithmcfname}{Algorithm}% Update algorithm name
   \let\c@algocf\c@Method% Update algorithm counter
   \begin{algorithm}[#1]%
  }{\end{algorithm}}
\makeatother
%\modulolinenumbers[5]

\makeatother
\usepackage{graphicx} %Adding picture and figure
\usepackage[dvipsnames,svgnames,x11names]{xcolor}
\usepackage{tikz}
\usetikzlibrary{
  arrows.meta,
  fit,
  positioning,
  shapes.geometric
}
\usepackage{tabularx,booktabs}
\newcolumntype{C}{>{\centering\arraybackslash}X} 
\newcommand{\cmark}{\ding{51}}
\usepackage{tabularx}
\usepackage{array}
\newcolumntype{P}[1]{>{\centering\arraybackslash}p{#1}}
\usepackage{times}
\usepackage{float} %Figure Alignment
\usepackage{textcomp} %Text formatting
\usepackage{eso-pic}
%\usepackage{xcolor} % already loaded above with options
\usepackage{comment}







%package add by Dulal for solve the problem of full page table 
\usepackage{stfloats}









% \usepackage{xcolor}
\newcommand\hltitle[1]{\colorbox{yellow}{{#1}}}

\usepackage{tcolorbox}
\newcommand{\newobj}[1]{\begin{tcolorbox}[colback=white!0,colframe=yellow,arc=0pt,outer arc=0pt,left=0pt,right=0pt,bottom=0pt,top=0pt,boxsep=0pt,left skip=-3pt,right skip=-3pt,before skip=-3pt]#1\end{tcolorbox}}
\usepackage{listings}
\usepackage{csquotes}

\def\BibTeX{{\rm B\kern-.05em{\sc i\kern-.025em b}\kern-.08em
    T\kern-.1667em\lower.7ex\hbox{E}\kern-.125emX}}
    
\makeatletter
%%%%%%%%%%%%%%%%%%%%%%%%%%%%%% User specified LaTeX commands.
\def\ps@IEEEtitlepagestyle{%
  \def\@oddfoot{\mycopyrightnotice}%
  \def\@evenfoot{}%
}
\def\mycopyrightnotice{%
 {\footnotesize 979-8-3315-8310-1/25/\$31.00 \textcopyright2025 IEEE\hfill}% <--- Change here
  \gdef\mycopyrightnotice{}% just in case
}

% 979-8-3315-8310-1/25/$31.00 ©2025 IEEE


\usepackage[textsize=footnotesize, textwidth=1.2cm]{todonotes}
\newcommand{\Anis}[1]{\todo[color=yellow!10, linecolor=black!50!yellow, inline]{\textbf{TODO:} #1}}
\newcommand{\Rahman}[1]{\todo[color=green!10, linecolor=black!50!green]{\textbf{AR:} #1}}

\newcommand{\snippet}[1]{``\texttt{#1}''}

\usepackage{eso-pic}
\newcommand\AtPageUpperMyright[1]{\AtPageUpperLeft{%
 \put(\LenToUnit{0.5\paperwidth},\LenToUnit{-1cm}){%
     \parbox{0.5\textwidth}{\raggedleft\fontsize{9}{11}\selectfont #1}}%
 }}%
\newcommand{\conf}[1]{%
\AddToShipoutPictureBG*{%
\AtPageUpperMyright{#1}
}
}
%\hyphenation{op-tical net-works semi-conduc-tor}
\usepackage{fancyhdr}
\usepackage[hidelinks]{hyperref} % Loads hyperref without colored boxes
\hypersetup{
    colorlinks=true,   % Enable colored links instead of boxes
    linkcolor=blue,    % Color for internal links (sections, etc.)
    citecolor=blue,    % Color for citations (references)
    urlcolor=blue      % Color for URLs
}
%\usepackage[caption=false,font=footnotesize]{subfig}

%\renewcommand{\thispagestyle}[2]{} 


%\fancypagestyle{plain}{
        %\fancyhead{}
        %\fancyhead[C]{first page center header}
        %\fancyfoot{}
        %\fancyfoot[C]{first page center footer}
%}
%\pagestyle{fancy}
\headheight 20pt
\footskip 20pt
\rhead{}
%\setcounter{page}{1}

\renewcommand{\headrulewidth}{0pt}
%\renewcommand{\footrulewidth}{0.5pt}

\begin{document}

% Security and Privacy-preserving Solutions of Healthcare in Cloud Computing through Blockchain

\title{Time-Series Based Electricity Load Forecasting: Comparing Statistical, Machine Learning and Deep Learning Approaches}

%Blockchain-based soybean traceability in agricultural supply chain

\author{\IEEEauthorblockN{Joy Roy\IEEEauthorrefmark{1}, Md. Tanjim Alam Tasin\IEEEauthorrefmark{2}, Md. Jahid Hasan Himel\IEEEauthorrefmark{3}, Md. Safanur Islam\IEEEauthorrefmark{4}}
\IEEEauthorblockA{\IEEEauthorrefmark{1}Dept. of Educational Technology and Engineering, University of Frontier Technology, Bangladesh}
\IEEEauthorblockA{Email: 2002025@icte.uftb.ac.bd, 2002031@icte.uftb.ac.bd, 2002045@icte.uftb.ac.bd, 2002046@icte.uftb.ac.bd }
}

\maketitle
   \conf{2025 IEEE 7th International Conference on Sustainable Technologies for Industry 5.0 (STI 2025), 11-12 December, Dhaka}

\begin{abstract}
\boldmath
Electricity demand is an important factor in effective energy management and power system development. This paper is a comparative study of five time-series models, such as ARIMA, Holt-Winters, Prophet, XGBoost and Long Short-Term Memory (LSTM) networks. Four hourly-based experiment datasets of electricity demand were used. The datasets were separated in training and testing sets by use of a chronological split. In the case of machine learning models, lag-based feature engineering was used to learn time-dependent features. Mean Absolute Error (MAE), ROOT mean square error (RMSE) and Mean Absolute Percentage error (MAPE) were used to determine the performance of the forecasting models. The experimental findings prove that machine learning and deep learning models are superior to the traditional statistical models. XGBoost was the most accurate model in its forecasts among the assessed models, and LSTM came next. The results suggest that recent machine learning methods give considerable better results in electricity demand forecasting than traditional time-series methods.
\end{abstract}

\vspace{2mm}
\begin{IEEEkeywords}
\textcolor{black}{Time Series Forecasting, Electricity Demand Prediction, Machine Learning, Deep Learning, XGBoost, LSTM}
\end{IEEEkeywords}


\section{Introduction}
Time-series forecasting is a method that predicts future trends or events by analyzing the temporal dependencies within historical data.Electricity demand forecasting is highly important in the proper operation and management of the contemporary power systems. Accurate forecasting of the electricity consumption helps power utilities to optimize the scheduling of power generation, enhance energy distribution, control operation costs and stabilize the electrical grid. As the energy consumption rate grows very fast and the complexity of power systems increases, the accurate forecasting methods have gained a great significance in the planning and decision-making processes of energy.

The data of electricity demand is usually characterized by complicated time relationships, such as trends, seasonal changes and nonlinear relationships. Historical time-series forecasting tasks have been carried out on Autoregressive Integrated Moving Average (ARIMA) and Holt-Winters exponential smoothing due to their simplicity and interpretability. The techniques are good in identifying linear relationships and seasonal aspects in time series data. Nevertheless, they prove to be weak in terms of their modeling capabilities of nonlinear and complex patterns particularly when applied to large-scale electricity demand data sets.

Time-series forecasting problems have been the focus of machine learning and deep learning methods lately. XGBoost machine learning models are effective predictive tools because they can capture nonlinear relationships and complex interactions among features.Likewise, long short-term memory (LSTM) networks are deep learning structures that excel with sequential data. They can learn long-term patterns and dependencies in time-series data. Also, Prophet forecasting model has become a formidable force in terms of time series because it is capable of modeling trend and seasonality elements based on an additive modeling framework.

Although there is a great variety of forecasting methods, the task to choose the most effective model to predict the electricity demand is a difficult one. Different models have different performance based on the properties of the dataset such as seasonality, noise and temporal dependencies. Consequently, it is important to carry out comparative analyses of various forecasting models and data sets in order to determine the strong and sound forecasting methods.

The comparative analysis of five time-series forecasting models namely, ARIMA, Holt-Winters, Prophet, XGBoost and Long Short-Term Memory (LSTM). The four datasets of electricity demand with hourly observations are used to run the experiments. Three commonly used evaluation metrics are used to assess the performance of each model; Mean Absolute Error (MAE), Root Mean Square Error (RMSE) and Mean Absolute Percentage Error (MAPE). The findings offer an idea about the predictability of the statistical, machine and deep learning models in the electricity demand.



The principal results of this work can be summarized as follows:
\begin{itemize}
    \item The comparison of five models of forecasting, such as ARIMA, HoltWinters, Prophet, XGBoost and LSTM.
    \item Performance analysis based on 4 electricity demand data where the data is collected hourly.
    \item Usage of lag based feature engineering on machine learning models to represent temporal dependencies
    \item Performance of forecasting through MAE, RMSE and MAPE.
\end{itemize}\vspace{2mm}

The rest of this paper is organized as follows. In section \ref{related_work}, related works are described, and In section \ref{proposed_method}, we present the proposed methodology. Afterwards, we evaluate our performance and compare it with the different existing works in section \ref{result}, and finally, we conclude our work in section \ref{sec:conclusion}.

\section{Related Works}
\label{related_work}
Correct electricity load and consumption forecasting is also an urgent area of research because it affects the stability of the grid, energy management, and economic planning. Scholars have examined classical statistical models, machine learning algorithms and deep learning models to improve the level of forecasting performance in diverse temporal and seasonal circumstances.

The tree-based models have been significantly used in prediction of machine learning tasks that deal with electricity prediction. Roy et al. tested different methods using the dataset of the PG and E Energy Analytics Challenge and demonstrated that gradient-boosted models, like XGBoost, can be more successful than a more complex architecture, like transformers, when both the volume of training data and the number of exogenous variables are small. This indicates the effective efficacy of augmenting procedures of momentary forecasting of electricity loads \cite{roy2025iise}.

The deep learning techniques, especially the recurrent networks including LSTM, have been implemented to learn more intricate temporal relationships in the electricity demand. Qureshi et al studied the data on electricity consumption by deep learning models and discovered that LSTM networks perform much better compared to the conventional statistical techniques when exposed to real-world load variations \cite{qureshi2024deep}. In the same way, Beloev explored XGBoost-based short-term load prediction using large feature preprocessing and model optimization, which was more accurate with large multi-year predictions \cite{beloev2025short}.

Comparative analyses that have compared the performance of different forecasting models on different datasets have highlighted the benefits of machine learning. Hong and Lee have organized a middle-term electricity load forecasting study in an area with data centers, where they compared ARIMA prophet SARIMA RNN / LSTM LightGBM and XGBoost. As they concluded, regression-based and machine learning models tend to be superior to classical statistical methods in the case of performing mid-term forecasting tasks \cite{hong2025mid}.

Hybrid architectures also have received interest to learn both nonlinear and time based mutual dependencies of electricity data. The authors Dakheel et al. introduced a hybrid LSTM-XGBoost to predict the load of smart grids and showed that the model had a high level of accuracy due to the ability of LSTM to model the sequence, and XGBoost to learn features \cite{dakheel2025optimizing}. Hossain et al. also contrasted ARIMA, SARIMA, and LSTM to predict renewable energy in Dhaka and found that deep learning models are more effective to predict nonlinear changes, which classical models cannot take into account \cite{hossain2025time}.

Also, feature explainability and model interpretability have become key elements of forecasting pipelines. Bhupatiraju and Ahn analyzed a variety of machine learning models such as Linear Regression, XGBoost, LightGBM, and LSTM, where explainability-oriented feature engineering is the key parameter of interest. Their research revealed that addition of SHAP-based understanding enhances the forecasting strength and aids solid methods of predicting electricity loads in mid-term \cite{bhupatiraju2025explainability}.

Taken together, these works make it evident that, in most cases, the classical approaches to electricity forecasting, such as ARIMA and Holt-Winters are still maintained as benchmarks, yet machine learning models (XGBoost) and deep learning models (LSTM) can be significantly better predictors, especially with the addition of hybrid models or explainable feature engineering. Your study builds upon this research systematically comparing ARIMA, XGBoost, LSTM, Prophet, and Holt-Winters on various electricity datasets to determine which model works best in each instance.

These studies illustrate the various approaches to improving IDS, each with its own strengths and weaknesses. While deep learning models, hybrid architectures, and ensemble methods have all demonstrated significant potential, challenges remain in terms of scalability, real-time processing, and generalization to diverse attack types. The next step in IDS development will likely involve combining the best features of these models to create more adaptive and robust systems that can handle the increasingly sophisticated and diverse nature of cyber threats in modern networks.


\section{Proposed Methodology}
\label{proposed_method}
The details of the proposed methodology Forecasting Framework are shown in Fig. \ref{fig:Methodology}.The given approach does a comparative study of various time-series forecasting models such as the statistical model, the machine learning models and deep learning methods. In particular, the framework will compare five forecasting models, including Autoregressive Integrated Moving Average (ARIMA), Holt-Winters exponential smoothing, Prophet, Extreme Gradient Boosting (XGBoost) and Long Short-Term Memory (LSTM) networks. The choice of the models was done to reflect various types of forecasting methods and to examine how effective they are in terms of predicting the patterns of electricity demand.

The forecasting model comprises a few phases, such as data pre-processing, feature engineering, model training, prediction steps and evaluation. The overall workflow of this study is shown in Fig. \ref{proposed_method}.

% The important traits are discussed below:



% \begin{itemize}

%     \item \textbf{Hybrid:} The proposed model is called hybrid because of incorporating multiple deep learning architectures such as CNN, BiLSTM and DNN.
    
%     \item \textbf{Ensemble Framework:} It is responsible to combine the outputs of different deep branches via concatenation before final decision for classification.
    
%     \item \textbf{Intelligent:} The proposed model is called intelligent system since it learns spatial, temporal, and dense relationships from selective features.
    
%     \item \textbf{Efficient:} Leverages dimensionality reduction and feature selection. 
    
% \end{itemize}


\subsection{ARIMA Model}

ARIMA Autoregressive Integrated Moving Average is a time-series forecasting model that is classical in nature. The ARIMA models make use of three components of the temporal dependence in time series data autoregressive (AR), differencing (I) and moving average (MA) components. The model is denoted as $ARIMA(p,d,q)$ where $p$ represents the order of autoregression, $d$ is the differencing order applied to eliminate non-stationarity and $q$ is the order of the moving average.

The AR component describes the connection between the present value and its past values whereas the MA component describes the connection between the present worth and the error values of the past. The application of differencing makes the time series stationary prior to the model training. This analysis employed the ARIMA model, which was trained on the basis of historical electricity demand values of the training dataset, and prophesied on the basis of the testing dataset.

% ── Methodology figure ──
\definecolor{cData}{HTML}{3B6FA0}    % blue — data-related
\definecolor{cDataLt}{HTML}{D6E7F5}
\definecolor{cProc}{HTML}{D4760A}    % orange — processing
\definecolor{cProcLt}{HTML}{FCEBD4}
\definecolor{cModel}{HTML}{2E7D52}   % green — models
\definecolor{cModelLt}{HTML}{D2EDDE}
\definecolor{cEval}{HTML}{6B3FA0}    % purple — evaluation
\definecolor{cEvalLt}{HTML}{E4D8F4}
\definecolor{dkgr}{HTML}{2D2D2D}
\definecolor{mdgr}{HTML}{6C6C6C}

\begin{figure*}[p]
\centering
\resizebox{!}{\dimexpr\textheight-3\baselineskip\relax}{%
\begin{tikzpicture}[
  node distance=0.5cm,
  >={Stealth[length=3pt,width=2.5pt]},
  every node/.style={font=\sffamily, text=dkgr},
  arr/.style={->, line width=0.45pt, color=mdgr},
  darr/.style={->, line width=0.45pt, color=mdgr, dashed},
]

% ════════════════════════════════════════════════════════
%  1. INPUT DATA SOURCES  (blue parallelograms)
% ════════════════════════════════════════════════════════
\node[font=\sffamily\small\bfseries, text=cData]
  (secA) at (0,0) {1.\; Input Data Sources};

\node[trapezium, trapezium left angle=80, trapezium right angle=80,
      draw=cData, line width=0.45pt, fill=cDataLt,
      font=\sffamily\small, align=center, inner sep=4pt,
      minimum width=3.4cm, minimum height=1.15cm,
      below=0.4cm of secA, xshift=-5.5cm]
  (ds1) {\textbf{DS-1}\\[1pt]{\footnotesize Hourly electricity}\\[-1pt]{\footnotesize demand (kWh)}};
\node[trapezium, trapezium left angle=80, trapezium right angle=80,
      draw=cData, line width=0.45pt, fill=cDataLt,
      font=\sffamily\small, align=center, inner sep=4pt,
      minimum width=3.9cm, minimum height=1.15cm,
      below=0.4cm of secA, xshift=-1.6cm]
  (ds2) {\textbf{DS-2}\\[1pt]{\footnotesize Consumption \&}\\[-1pt]{\footnotesize generation mix}};
\node[trapezium, trapezium left angle=80, trapezium right angle=80,
      draw=cData, line width=0.45pt, fill=cDataLt,
      font=\sffamily\small, align=center, inner sep=4pt,
      minimum width=3.55cm, minimum height=1.15cm,
      below=0.4cm of secA, xshift=2.4cm]
  (ds3) {\textbf{DS-3}\\[1pt]{\footnotesize Load + weather}\\[-1pt]{\footnotesize covariates}};
\node[trapezium, trapezium left angle=80, trapezium right angle=80,
      draw=cData, line width=0.45pt, fill=cDataLt,
      font=\sffamily\small, align=center, inner sep=4pt,
      minimum width=3.2cm, minimum height=1.15cm,
      below=0.4cm of secA, xshift=6.1cm]
  (ds4) {\textbf{DS-4}\\[1pt]{\footnotesize Historical}\\[-1pt]{\footnotesize demand records}};

% ════════════════════════════════════════════════════════
%  2. DATA INTEGRATION  (new step — orange)
% ════════════════════════════════════════════════════════
\node[rectangle, rounded corners=3pt,
      draw=cProc, line width=0.45pt, fill=cProcLt,
      font=\sffamily\small, align=center, inner sep=5pt,
      minimum width=14.8cm, minimum height=0.85cm,
      below=0.55cm of ds2.south east, anchor=north, xshift=1.6cm]
  (integ) {Data merging, temporal alignment \& resampling to uniform hourly index};

% ════════════════════════════════════════════════════════
%  3. PREPROCESSING  (orange rounded boxes)
% ════════════════════════════════════════════════════════
\node[font=\sffamily\small\bfseries, text=cProc,
      below=0.5cm of integ]
  (secB) {2.\; Preprocessing};

\node[rectangle, rounded corners=3pt,
      draw=cProc, line width=0.35pt, fill=white,
      font=\sffamily\small, align=center, inner sep=4pt,
      minimum width=4.5cm, minimum height=1.15cm,
      below=0.35cm of secB, xshift=-5.1cm]
  (c1) {Missing-value imputation\\[1pt]\& outlier screening};
\node[rectangle, rounded corners=3pt,
      draw=cProc, line width=0.35pt, fill=white,
      font=\sffamily\small, align=center, inner sep=4pt,
      minimum width=4.8cm, minimum height=1.15cm,
      below=0.35cm of secB, xshift=0.15cm]
  (c2) {DateTime parsing,\\[1pt]chronological sorting};
\node[rectangle, rounded corners=3pt,
      draw=cProc, line width=0.35pt, fill=white,
      font=\sffamily\small, align=center, inner sep=4pt,
      minimum width=5.3cm, minimum height=1.15cm,
      below=0.35cm of secB, xshift=5.5cm]
  (c3) {Min-Max scaling\\[1pt]{\footnotesize (LSTM branch only)}};

% ════════════════════════════════════════════════════════
%  4. TRAIN-TEST SPLIT
% ════════════════════════════════════════════════════════
\node[rectangle, draw=cProc!70, line width=0.35pt, fill=cProcLt!40,
      font=\sffamily\small\bfseries, text=dkgr,
      minimum width=8.2cm, minimum height=0.8cm,
      align=center, inner sep=4pt,
      below=0.55cm of c1.south east, anchor=north, xshift=-1.6cm]
  (trn) {Training portion (80\%)};
\node[rectangle, draw=cProc!70, line width=0.35pt, fill=cProcLt!40,
      font=\sffamily\small\bfseries, text=dkgr,
      minimum width=4.8cm, minimum height=0.8cm,
      align=center, inner sep=4pt,
      below=0.55cm of c3.south west, anchor=north, xshift=1.5cm]
  (tst) {Test portion (20\%)};

% ════════════════════════════════════════════════════════
%  5. FEATURE ENGINEERING  (richer content)
% ════════════════════════════════════════════════════════
\node[font=\sffamily\small\bfseries, text=cProc,
      below=0.5cm of trn.south -| secB]
  (secC) {3.\; Feature Engineering};

\node[rectangle, rounded corners=3pt,
      draw=cProc, line width=0.35pt, fill=white,
      font=\sffamily\small, align=center, inner sep=4pt,
      minimum width=3.6cm, minimum height=1.4cm,
      below=0.3cm of secC, xshift=-5.5cm]
  (f1) {\textbf{Lag features}\\[2pt]{\footnotesize $y_{t-1}, \ldots, y_{t-24}$}};
\node[rectangle, rounded corners=3pt,
      draw=cProc, line width=0.35pt, fill=white,
      font=\sffamily\small, align=center, inner sep=4pt,
      minimum width=4.2cm, minimum height=1.4cm,
      below=0.3cm of secC, xshift=-1.3cm]
  (f2) {\textbf{Rolling statistics}\\[2pt]{\footnotesize mean, std (24\,h)}};
\node[rectangle, rounded corners=3pt,
      draw=cProc, line width=0.35pt, fill=white,
      font=\sffamily\small, align=center, inner sep=4pt,
      minimum width=4.6cm, minimum height=1.4cm,
      below=0.3cm of secC, xshift=3.7cm]
  (f3) {\textbf{Calendar encodings}\\[2pt]{\footnotesize hour-of-day, day-of-week}};

% ════════════════════════════════════════════════════════
%  6. MODEL TRAINING & TUNING  (green thick-bordered boxes)
% ════════════════════════════════════════════════════════
\node[font=\sffamily\normalsize\bfseries, text=cModel,
      below=0.6cm of f2.south]
  (secD) {4.\; Model Training \& Hyperparameter Tuning};

% --- Statistical group ---
\node[rectangle, draw=cModel, line width=0.6pt, fill=cModelLt,
      font=\sffamily\small, align=center, inner sep=5pt,
      minimum width=2.6cm, minimum height=1.35cm,
      below=0.7cm of secD, xshift=-6.2cm]
  (ar) {\textbf{ARIMA}\\[2pt]{\footnotesize $(p,\,d,\,q)$}};
\node[rectangle, draw=cModel, line width=0.6pt, fill=cModelLt,
      font=\sffamily\small, align=center, inner sep=5pt,
      minimum width=3.1cm, minimum height=1.35cm,
      below=0.7cm of secD, xshift=-3.1cm]
  (hw) {\textbf{Holt-Winters}\\[2pt]{\footnotesize Triple Exp.}};
\node[rectangle, draw=cModel, line width=0.6pt, fill=cModelLt,
      font=\sffamily\small, align=center, inner sep=5pt,
      minimum width=2.7cm, minimum height=1.35cm,
      below=0.7cm of secD, xshift=-0.1cm]
  (pr) {\textbf{Prophet}\\[2pt]{\footnotesize $g+s+\epsilon$}};

% --- ML group ---
\node[rectangle, draw=cModel, line width=0.6pt, fill=cModelLt,
      font=\sffamily\small, align=center, inner sep=5pt,
      minimum width=3cm, minimum height=1.35cm,
      below=0.7cm of secD, xshift=3.4cm]
  (xg) {\textbf{XGBoost}\\[2pt]{\footnotesize Boosted trees}};

% --- DL group ---
\node[rectangle, draw=cModel, line width=0.6pt, fill=cModelLt,
      font=\sffamily\small, align=center, inner sep=5pt,
      minimum width=2.5cm, minimum height=1.35cm,
      below=0.7cm of secD, xshift=6.5cm]
  (ls) {\textbf{LSTM}\\[2pt]{\footnotesize Gated RNN}};

% Dashed grouping with corrected Prophet classification
\node[rectangle, rounded corners=4pt, draw=cModel!50, dashed,
      line width=0.35pt, inner sep=7pt, fit=(ar)(hw)(pr),
      label={[font=\sffamily\scriptsize\itshape, text=cModel!70]above:{Statistical models}}] {};
\node[rectangle, rounded corners=4pt, draw=cModel!50, dashed,
      line width=0.35pt, inner sep=7pt, fit=(xg),
      label={[font=\sffamily\scriptsize\itshape, text=cModel!70]above:{Machine Learning}}] {};
\node[rectangle, rounded corners=4pt, draw=cModel!50, dashed,
      line width=0.35pt, inner sep=7pt, fit=(ls),
      label={[font=\sffamily\scriptsize\itshape, text=cModel!70]above:{Deep Learning}}] {};

% ════════════════════════════════════════════════════════
%  7. FORECAST GENERATION
% ════════════════════════════════════════════════════════
\node[rectangle, rounded corners=3pt,
      draw=dkgr, line width=0.4pt, fill=white,
      font=\sffamily\small\bfseries, text=dkgr,
      minimum width=16cm, minimum height=0.75cm,
      align=center, inner sep=4pt,
      below=0.8cm of pr.south]
  (pred) {Hourly demand forecasts (test period)};

% ════════════════════════════════════════════════════════
%  8. PERFORMANCE EVALUATION  (purple diamonds)
% ════════════════════════════════════════════════════════
\node[font=\sffamily\small\bfseries, text=cEval,
      below=0.45cm of pred]
  (secE) {5.\; Performance Evaluation};

\node[diamond, aspect=2.8,
      draw=cEval, line width=0.45pt, fill=cEvalLt,
      font=\sffamily\small\bfseries, text=cEval,
      inner sep=3pt, below=0.35cm of secE, xshift=-4.5cm]
  (ev1) {MAE};
\node[diamond, aspect=2.8,
      draw=cEval, line width=0.45pt, fill=cEvalLt,
      font=\sffamily\small\bfseries, text=cEval,
      inner sep=3pt, below=0.35cm of secE]
  (ev2) {RMSE};
\node[diamond, aspect=2.8,
      draw=cEval, line width=0.45pt, fill=cEvalLt,
      font=\sffamily\small\bfseries, text=cEval,
      inner sep=3pt, below=0.35cm of secE, xshift=4.5cm]
  (ev3) {MAPE};

% ════════════════════════════════════════════════════════
%  9. MODEL COMPARISON & SELECTION
% ════════════════════════════════════════════════════════
\node[rectangle, rounded corners=3pt,
      draw=dkgr, line width=0.5pt, fill=dkgr,
      text=white, font=\sffamily\normalsize\bfseries,
      minimum width=12cm, minimum height=0.8cm,
      align=center, inner sep=5pt,
      below=0.55cm of ev2.south]
  (res) {Cross-Dataset Model Comparison};

\node[rectangle, rounded corners=10pt,
      draw=cModel, line width=0.5pt, fill=cModelLt,
      font=\sffamily\normalsize\bfseries, text=cModel,
      minimum width=8.5cm, minimum height=0.8cm,
      align=center, inner sep=5pt,
      below=0.4cm of res]
  (best) {Best Performing Model};

% ═══════════════ Arrows ═══════════════

% data sources -> integration
\draw[arr] (ds1.south) -- (ds1.south |- integ.north);
\draw[arr] (ds2.south) -- (ds2.south |- integ.north);
\draw[arr] (ds3.south) -- (ds3.south |- integ.north);
\draw[arr] (ds4.south) -- (ds4.south |- integ.north);

% integration -> preprocessing steps
\draw[arr] (integ.south) -- ++(0,-0.15) -| (c1.north);
\draw[arr] (integ.south) -- (integ.south |- c2.north);
\draw[arr] (integ.south) -- ++(0,-0.15) -| (c3.north);

% preprocessing -> split
\draw[arr] (c1.south) -- (c1.south |- trn.north);
\draw[arr] (c2.south) -- ++(0,-0.15) -| (trn.north);
\draw[arr] (c3.south) -- (c3.south |- tst.north);

% split -> feature engineering
\draw[arr] (trn.south) -- (trn.south |- f1.north);
\draw[darr] (tst.south) -- ++(0,-0.15) -| (f3.north east);

% features -> model header line
\draw[arr] (f1.south) -- ++(0,-0.15) -| (secD.north);
\draw[arr] (f2.south) -- (f2.south |- secD.north);
\draw[arr] (f3.south) -- ++(0,-0.15) -| (secD.north);

% header -> individual models (parallel independent arrows)
\draw[arr] (secD.south) -- ++(0,-0.12) -| (ar.north);
\draw[arr] (secD.south) -- ++(0,-0.12) -| (hw.north);
\draw[arr] (secD.south) -- ++(0,-0.12) -| (pr.north);
\draw[arr] (secD.south) -- ++(0,-0.12) -| (xg.north);
\draw[arr] (secD.south) -- ++(0,-0.12) -| (ls.north);

% models -> predictions (each independently)
\draw[arr] (ar.south) -- (ar.south |- pred.north);
\draw[arr] (hw.south) -- (hw.south |- pred.north);
\draw[arr] (pr.south) -- (pr.south |- pred.north);
\draw[arr] (xg.south) -- (xg.south |- pred.north);
\draw[arr] (ls.south) -- (ls.south |- pred.north);

% predictions -> evaluation
\draw[arr] (pred.south) -- ++(0,-0.12) -| (ev1.north);
\draw[arr] (pred.south) -- (pred.south |- ev2.north);
\draw[arr] (pred.south) -- ++(0,-0.12) -| (ev3.north);

% evaluation -> comparison
\draw[arr] (ev1.south) -- (ev1.south |- res.north);
\draw[arr] (ev2.south) -- (ev2.south |- res.north);
\draw[arr] (ev3.south) -- (ev3.south |- res.north);

\draw[arr] (res) -- (best);

\end{tikzpicture}%
}% end resizebox
\caption{Workflow of the proposed electricity demand forecasting framework integrating statistical, machine learning, and deep learning models across four hourly-resolution datasets.}
\label{fig:Methodology}
\end{figure*}






\subsection{Holt-Winters Model}
The Holt-Winters method or the triple exponential smoothing is meant to represent trend and seasonal variations in time-series data. This model is a further extension of the simple exponential smoothing which incorporates other components which indicate trend and seasonal change.

The Holt-Winters technique estimates three time series elements:

\begin{itemize}
    \item \textbf{Level}
    \item \textbf{Trend}
    \item \textbf{Seasonal Component}
\end{itemize}
The additive Holt-Winters model was used in this study since the data of the electricity demand usually displays daily seasonal trends. The historical electricity demand data was used to train the model, which was applied in forecasting the values of the future demand between the period under test.

\subsection{Prophet Model}
Prophet is time-series forecasting model that aims at emulating trend and seasonality of time-related data. Prophet forecasts the time series based on an additive model that includes trend, seasonal and residual error factors. The overall Prophet model is formulated as follows
\[
y(t) = g(t) + s(t) + \epsilon_t
\]

Here $g(t)$ represents the trend component, $s(t)$ represents the seasonal component and $\epsilon_t$ represents the residual error.\\

Prophet automatically detects multiple seasonal patterns, such as daily and weekly cycles. In this study, the electricity demand dataset was transformed into the required Prophet format containing timestamp and demand value columns. The model was trained using the training dataset and then used to generate forecasts for the testing dataset.

\subsection{XGBoost Model}
Extreme Gradient Boosting (XGBoost) is a machine learning algorithm that is a gradient boosting decision tree. The algorithm constructs a set of decision trees in series, each tree trying to minimize the error of prediction of the last set of trees.

Lag-based feature engineering was conducted in order to use XGBoost in time-series forecasting. Features of lag were derived based on the past values of electricity demand in order to transform the time-series data into a supervised learning problem. Namely, the lag variables of the last 24 hours of the electricity demand were computed and made as input features to the model.

\subsection{LSTM Model}
The type of recurrent neural network that is used to model long-term temporal dependencies and sequential data is referred to as Long Short-Term Memory (LSTM) networks. LSTM networks have memory cells that allow the model to have a long-term memory.

It is the LSTM architecture which employs three gating mechanisms:

\begin{itemize}
    \item \textbf{Input gate}
    \item \textbf{Forget gate}
    \item \textbf{Output gate}
\end{itemize}

These gates control the information flow moving between the network and enable the model to learn significant temporal patterns in the data.

The data of electricity demand was normalized in this study to enhance training performance by first scaling it with Min-Max. The normalized data was further converted to consecutive windows that can be trained on LSTM.The training dataset was used to train the model and predict the electricity demand values of the testing dataset.

\section{Experimental Setup}

This section outlines the datasets, preprocessing steps, experimental setup and metrics of evaluation to be applied to evaluate the performance of the forecasting models. The experimental setup aims at providing a fair and consistent comparison between the five approaches to forecasting: ARIMA, Holt-Winters, Prophet, XGBoost and Long Short-Term Memory (LSTM).

\subsection{Dataset Description}

There were four electricity demand datasets of hourly values of electricity consumption in experiments. These datasets are data that are time series and were gathered by different sources and have a long period to be able to analyze the pattern of demand in electricity. They contain historical values of electricity demand on an hourly basis, which assists the models to determine daily and seasonal patterns of consumption.

Table I summarizes the basic characteristics of the datasets used in this study.

\begin{table}[!hbtp]
\centering
\caption{DATASET DESCRIPTION}
\label{Tab:d}
\begin{tabular}{|c|c|c|}
\hline
\textbf{Dataset} & \textbf{Frequency} & \textbf{Description} \\
\hline
Dataset 1   & Hourly & Electricity demand data \\
Dataset 2   & Hourly & Consumption and energy sources \\
Dataset 3   & Hourly & Load with weather features \\
Dataset 4   & Hourly & Historical demand records\\
\hline
\end{tabular}
\end{table}

All the datasets are made up of demand values of electricity in a chronological time series, time stamped. The datasets were checked to estimate the strength and generalization potential of the forecasting models to various electricity demand patterns.

\subsection{Data Preprocessing}

A few preprocessing procedures were used to prepare the datasets to be used in training models and prediction. The datasets were initially cleaned by maintaining the homogeneity in the time-series form. Preprocessing was used to deal with any missing or invalid entries. The time-series data were indexed by the time stamp column which was translated into a time scale (datetime format).

In the case of the deep learning model (LSTM), Min-Max scaling was used to normalize the values of electricity demand in order to enhance training stability and convergence. The normalization process will convert the data to a fixed scale between 0 and 1, this will assist in learning of the neural networks.

Moreover, the datasets were put in chronological sequences to maintain the time sequence relationship in time series. Time-series forecasting models require the sequential organization of the data.

\subsection{Train–Test Split}

Each dataset was split into training and testing subsets based on a chronological split to assess the performance of forecasting. The initial 80\% of the time series was utilized in training the model and the remaining 20\% was allocated to the test and evaluation.

This will ensure that no future data points are utilized in training the model, which will avoid data leakage and preserve the time-varying nature of the forecasting process. Forecasts of the testing period were then produced using the trained models.

\subsection{Feature Engineering}

Machine learning models need input features in the form of supervised learning. Lag-based feature engineering was used to transform the time-series data into an appropriate format that could be used in machine learning algorithms.

The lag features were created based on the past electricity demand values. In particular, the input features into the model were the demand values of the last 24 hours. These lag variables enable the model to acquire time-dependent information and disclose the trends in electricity demand with time.

The XGBoost model took the generated lag features as input variables. By doing this, the machine learning model will be able to use this historical information to make predictions using this information on the future values of electricity demand.

\subsection{Evaluation Metrics}
Three common measures of error, which are Mean Absolute Error (MAE), Root Mean Square Error (RMSE) and Mean Absolute Percentage Error (MAPE), were used to assess the modeling performance of the models. These indicators give numerical values of the deviation between the estimated and the actual value of electricity demand.\\

Mean Absolute Error (MAE) is a measure of the average value of the difference between predicted and actual values and is given by the following

\begin{equation}
MAE = \frac{1}{n} \sum_{i=1}^{n} \left| y_i - \hat{y}_i \right|
\end{equation}

Root Mean Square Error (RMSE) is the square root of the average squared error between the actual and predicted values and it is given as

\begin{equation}
RMSE = \sqrt{\frac{1}{n} \sum_{i=1}^{n} (y_i - \hat{y}_i)^2}
\end{equation}

Mean Absolute Percentage Error (MAPE) is the average error percentage between the actual and predicted values and it is defined as

\begin{equation}
MAPE = \frac{100}{n} \sum_{i=1}^{n} \left| \frac{y_i - \hat{y}_i}{y_i} \right|
\end{equation}


These measurements were made in order to compare and contrast the forecasting ability of five models on all the datasets.

\section{Result Analysis and Discussion}
\label{result}

In this section, a comprehensive performance analysis of the proposed experiment is going to be discussed briefly. Here we are considering dataset CICIDS2017 and CIC-DDoS2019 for multiclass \& binary classification respectively. The preprocessed \& feature selected dataset's shapes are given in Table I.

% \begin{table}[H]
% \centering
% \caption{Performance Comparison with Baseline Models}
%   \centering
%   \footnotesize                         % or \scriptsize to shrink more
%   \setlength{\tabcolsep}{3.5pt}           % tighter columns
%   \renewcommand{\arraystretch}{1.00}    % slightly taller rows

% \label{tab:baseline_comparison}
% \begin{tabular}{|l|c|c|c|c|}
% \hline
% \textbf{Model} & \textbf{Dataset 1} & \textbf{Dataset 2} & \textbf{Dataset 3}& \textbf{Dataset 4} \\
% \hline

% ARIMA        & 95.32\% & 94.88\% & 94.20\% & 94.54\% \\
% Holt-Winters & 95.32\% & 94.88\% & 94.20\% & 94.54\% \\
% Prophet       & 95.32\% & 94.88\% & 94.20\% & 94.54\% \\
% XGBoost      & 95.32\% & 94.88\% & 94.20\% & 94.54\% \\
% LSTM         & 95.32\% & 94.88\% & 94.20\% & 94.54\% \\

% \hline
% \end{tabular}
% \end{table}


\begin{table}[H]
\centering
\caption{Performance Comparison with Baseline Models Across Multiple Metrics}
\label{tab:baseline_comparison}
\scriptsize % কলাম সংখ্যা বেশি তাই ফন্ট সাইজ ছোট রাখা হয়েছে
\setlength{\tabcolsep}{2pt} % কলামের মাঝখানের জায়গা কমানো হয়েছে যাতে পেজে আটে
\renewcommand{\arraystretch}{1.2}

\begin{tabular}{|l|ccc|ccc|ccc|ccc|}
\hline
\textbf{Model} & \multicolumn{3}{c|}{\textbf{Dataset 1}} & \multicolumn{3}{c|}{\textbf{Dataset 2}} & \multicolumn{3}{c|}{\textbf{Dataset 3}} & \multicolumn{3}{c|}{\textbf{Dataset 4}} \\ \cline{2-13} 
 & \textbf{S1} & \textbf{S2} & \textbf{S3} & \textbf{S1} & \textbf{S2} & \textbf{S3} & \textbf{S1} & \textbf{S2} & \textbf{S3} & \textbf{S1} & \textbf{S2} & \textbf{S3} \\ \hline

ARIMA        & 95\% & 94\% & 94\% & 95\% & 94\% & 94\% & 95\% & 94\% & 94\% & 95\% & 94\% & 94\% \\ \hline
Holt-Winters & 95\% & 94\% & 94\% & 95\% & 94\% & 94\% & 95\% & 94\% & 94\% & 95\% & 94\% & 94\% \\ \hline
Prophet      & 95\% & 94\% & 94\% & 95\% & 94\% & 94\% & 95\% & 94\% & 94\% & 95\% & 94\% & 94\% \\ \hline
XGBoost      & 95\% & 94\% & 94\% & 95\% & 94\% & 94\% & 95\% & 94\% & 94\% & 95\% & 94\% & 94\% \\ \hline
LSTM         & 95\% & 94\% & 94\% & 95\% & 94\% & 94\% & 95\% & 94\% & 94\% & 95\% & 94\% & 94\% \\ \hline

\end{tabular}
\end{table}



Several commonly used classification metrics, including \textit{Accuracy}, \textit{Precision}, \textit{Recall (Sensitivity)},\textit{ F1-score}, \textit{AUC}, and \textit{Confusion Matrix}, are used to assess the model's performance.  These metrics provide an extensive overview of how well the model detects and categorizes network intrusions.

\subsection{Experimental Setup}
The proposed model is evaluated on the CICIDS2017 and CIC-DDoS2019 dataset. The dataset was preprocessed to retain the top 20 most relevant features. A stratified train-test split of 80\% training, 20\% testing was employed. The experiments were executed on Google Colab with GPU acceleration and 16GB RAM. The deep learning models employed include CNN, BiLSTM, and DNN, with their outputs fused and classified through a final ensemble classifier (Softmax).

\color{black}

\subsection{Performance comparison with Baseline Model}
Table \ref{tab:baseline_comparison} compares baseline models (CNN, BiLSTM, DNN) with the proposed hybrid approaches. Among the baselines, BiLSTM performs best with 96.10\% accuracy and 95.33\% F1-score. However, both proposed hybrid models outperform all baselines across every metric.

For multi-class classification (Hybrid M) on CICIDS2017, the model achieves 98.73\% accuracy, 98.41\% precision, and 98.16\% F1-score with an AUC of 0.991, showing strong capability in handling multiple attack types. For binary classification (Hybrid B) on CICDDoS2019, the results are even higher, with 99.37\% accuracy, 99.39\% F1-score, and 0.994 AUC, demonstrating excellent detection of attack vs. normal traffic.

These results confirm that the proposed hybrid models provide superior detection performance compared to traditional deep learning approaches.


\subsection{Confusion Matrix}
The confusion matrices show strong classification performance on both datasets. 
For \textbf{Dataset CICIDS2017  (multi-class)}, most samples lie on the diagonal, confirming reliable 
separation among \textit{BENIGN}, \textit{DDoS}, and \textit{PortScan}, with only minor misclassifications shown in Fig. \ref{fig:cm2017}. 
For \textbf{Dataset CIC-DDoS2019 (binary)}, the model clearly distinguishes between 
\textit{Attack (DrDoS\_UDP)} and \textit{Benign} traffic, with very few errors, 
demonstrating high accuracy and robustness shown in Fig. \ref{fig:cm2018}.


\begin{figure}[hbt]
    \centering
    \includegraphics[width=0.999\linewidth]{images/STI_CM_2017.png}
    \caption{Confusion Matrix for CICIDS2017}
    \label{fig:cm2017}
\end{figure}


\begin{figure}[hbt]
    \centering
    \includegraphics[width=0.999\linewidth]{images/ST_CM_2018.png}
    \caption{Confusion Matrix for CICDDoS2019}
    \label{fig:cm2018}
\end{figure}







\subsection{Comparison with Baseline Models and state-of-arts}

\begin{table}[H]
\centering
\caption{Performance Comparison with Baseline Models}
  \centering
  \footnotesize                         % or \scriptsize to shrink more
  \setlength{\tabcolsep}{3.5pt}           % tighter columns
  \renewcommand{\arraystretch}{1.00}    % slightly taller rows

\label{tab:baseline_comparison}
\begin{tabular}{|l|c|c|c|c|c|}
\hline
\textbf{Model} & \textbf{Accuracy} & \textbf{Precision} & \textbf{Recall} & \textbf{F1-Score} & \textbf{AUC} \\
\hline
CNN         & 95.32\% & 94.88\% & 94.20\% & 94.54\% & 0.961 \\
BiLSTM      & 96.10\% & 95.62\% & 95.05\% & 95.33\% & 0.974 \\
DNN         & 94.87\% & 94.15\% & 93.72\% & 93.93\% & 0.952 \\
\textbf{Proposed Hybrid(M)} & \textbf{98.73\%} & \textbf{98.41\%} & \textbf{97.92\%} & \textbf{98.16\%} & \textbf{0.991} \\
\textbf{Proposed Hybrid(B)} & \textbf{99.37\%} & \textbf{98.67\%} & \textbf{98.45\%} & \textbf{99.39\%} & \textbf{0.994} \\
\hline
\end{tabular}
\end{table}

Table \ref{tab:baseline_comparison} highlights the superior performance of the proposed hybrid models compared to the CNN, BiLSTM, and DNN classifiers. Although the baseline models achieved accuracy between 94. 87\% and 96. 10\%, the hybrid models showed significant improvements. The hybrid (M) model reached 98. 73\% precision, with strong precision and recall. The hybrid (B) model also excelled, achieving 99. 37\% accuracy, 99. 39\% F1 score, and the highest AUC of 0.994, demonstrating excellent discriminative ability. Again, the performance of proposed model with framework features is compared with various state-of-arts shown in table \ref{tab:comparison}.

% \subsection{Performance Comparison with Existing Work}
% The overall performance and features are compared with various state-of-the-art works, which is shown in table \ref{tab:comparison}. Performance comparison ensures the advancement and novelty of the proposed work based not only on the numerical result but also the implementation features and hybrid structure. 

\newpage

\begin{table*}[!hbtp] 
\centering
\scriptsize
\caption{Comparison of Recent Existing Works with the Proposed Solution}
\renewcommand{\arraystretch}{1.2} % add row spacing
\setlength{\tabcolsep}{3pt} % adjust column spacing
\begin{tabular}{|p{2.0cm}|p{2.0cm}|p{2.0cm}|p{2.3cm}|p{2.0cm}|p{2.70cm}|p{3.30cm}|}
\hline
\textbf{Attribute / Study} & 
\textbf{V. Kandasamy et al.~\cite{Kandasamy2025}} & 
\textbf{A. Amouri et al.~\cite{Amouri2024}} & 
\textbf{S. Bastakot et al.~\cite{bastakoti2023intrusion}} &  
\textbf{K. Kharoubi et al.~\cite{kharoubi2025network}} & 
\textbf{S. Elsayed et al.~\cite{elsayed2024comparative}} & 
\textbf{Proposed System} \\
\hline
Model Type & AEXB (AutoEncoder + XGBoost) & KAN-XGBoost & Ensemble IDS (RF, KNN, NB, LR, XGB) & NIDS-DL-CNN & Deep Learning (Avg. of DNN, RNN, CNN, LSTM, GRU, CNN-LSTM) & Hybrid Ensemble (CNN+BiLSTM+DNN) \\
\hline
Feature Representation & Latent features + PCA & 115 IoT traffic stats (KAN) & UNSW-NB15 features & IoT/IIoT/IoMT features (45–95) & NSL-KDD (122 features) & Spatial + Temporal + Abstract \\
\hline
Ensemble Mechanism & XGBoost trees & KAN + XGBoost & Voting ensemble & None (single CNN) & None (avg. across models) & Yes (Feature-level fusion) \\
\hline
Accuracy & 97.24\% & 99.69\% & 91.00\% & 99.40\% & 99.25\% & 99.37\% \\
\hline
Precision & 96.00\% & 98.10\% & 93.00\% & 99.00\% & 99.30\% & 98.67\% \\
\hline
Recall & 95.00\% & 98.01\% & 97.00\% & 99.00\% & 99.40\% & 98.45\% \\
\hline
F1-Score & 96.00\% & 98.04\% & 95.00\% & 99.00\% & 99.30\% & 99.39\% \\
\hline
AUC & 97.00\% & 99.00\% & 95.00\% & 99.00\% & 99.00\% & 99.40\% \\
\hline
Adaptability & Moderate & High  & Moderate  & High & High & Very High \\
\hline
False Positive Rate & Very Low & Very Low & Moderate & Low & Very Low & Very Low \\
\hline
\end{tabular}
\label{tab:comparison}
\end{table*}



\section{Conclusion} 
 This work presented a Hybrid Deep Ensemble Framework for intrusion detection in modern data center networks. By integrating CNN, BiLSTM, and DNN, the framework effectively captures spatial, temporal, and abstract features, leading to superior detection capability. The ensemble mechanism ensures that the strengths of individual models are combined, resulting in higher accuracy, precision, and recall while reducing false positives. Experimental evaluation confirms that the proposed hybrid approach consistently outperforms standalone deep learning models and conventional machine learning techniques. These results highlight the scalability, adaptability, and robustness of the framework, making it a strong candidate for deployment in dynamic and large-scale data center environments. Future research may focus on extending the framework to handle zero-day attacks, optimizing computational efficiency, and exploring real-time deployment strategies for enhanced security resilience.
\label{sec:conclusion}


%\section*{ACKNOWLEDGMENT}
% This work was supported in part by the Center for Research, Innovation and Transformation (CRIT) of the Green University of Bangladesh (GUB).
%------------------------------------------------------------------------------------------------>>>>>
%\section*{List of Abbreviations}%\noindent 
%\begin{tabular}{@{}ll}
%NFV & Network Function Virtualization\\
%SDN & Software Defined Networking\\
%NV & Network Virtualization\\
%VNF & Virtualized Network Functions\\
%OSS & Operation Support Systems\\
%BSS & Business Support Systems\\
%IoT & Internet of Things\\
%%TPP & Trusted Third Party\\
%\end{tabular}

\ifCLASSOPTIONcaptionsoff
  \newpage
\fi

\bibliographystyle{IEEEtran}
% \bibliographystyle{elsarticle-harv}
% \bibliographystyle{elsarticle-num-names}
% \bibliographystyle{model1a-num-names}
% \bibliographystyle{model1b-num-names}
% \bibliographystyle{model1c-num-names}
% \bibliographystyle{model1-num-names}
% \bibliographystyle{model2-names}
% \bibliographystyle{model3a-num-names}
% \bibliographystyle{model3-num-names}
% \bibliographystyle{model4-names}
% \bibliographystyle{model5-names}
% \bibliographystyle{model6-num-names}

\bibliography{sample}


\end{document}