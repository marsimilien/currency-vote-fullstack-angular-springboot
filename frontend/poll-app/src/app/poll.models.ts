export interface OptionVote {
    voteOption: string | null;
    voteCount: number;
}


export interface Poll {
    id: number;
    question: string;
    options: OptionVote[];
    CurrencyAmount: number;
 }
