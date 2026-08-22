no = int(input())
origNo = no
sum_val = 0
while no > 0:
    digit = no % 10
    sum_val += digit * digit * digit
    no = no // 10

if sum_val == origNo:
    print(f"The number {origNo} is Armstrong")
else:
    print(f"The number {origNo} is not Armstrong")