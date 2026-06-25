<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<c:if test="${alertSuccess != null }">
<div class="alert alert-success d-flex align-items-center" role="alert">
	<div>
		<svg xmlns="http://www.w3.org/2000/svg" height="24" width="24" style="fill: #5bb58c"><path d="m10.6 16.6 7.05-7.05-1.4-1.4-5.65 5.65-2.85-2.85-1.4 1.4ZM12 22q-2.075 0-3.9-.788-1.825-.787-3.175-2.137-1.35-1.35-2.137-3.175Q2 14.075 2 12t.788-3.9q.787-1.825 2.137-3.175 1.35-1.35 3.175-2.138Q9.925 2 12 2t3.9.787q1.825.788 3.175 2.138 1.35 1.35 2.137 3.175Q22 9.925 22 12t-.788 3.9q-.787 1.825-2.137 3.175-1.35 1.35-3.175 2.137Q14.075 22 12 22Z"/></svg>
	</div>
	<p class="my-0" style="text-align: left; margin-left: 12px;">${alertSuccess }</p>
</div>
</c:if>
<c:if test="${alertDanger != null }">
<div class="alert alert-danger d-flex align-items-center" role="alert">
	<div>
		<svg xmlns="http://www.w3.org/2000/svg" height="24" width="24" style="fill: #f55866;"><path d="M12 17.2q.5 0 .838-.338.337-.337.337-.837 0-.5-.337-.837-.338-.338-.838-.338-.5 0-.837.338-.338.337-.338.837 0 .5.338.837.337.338.837.338ZM10.85 13h2.3V6.875h-2.3ZM12 22.2q-2.125 0-3.988-.8-1.862-.8-3.237-2.175Q3.4 17.85 2.6 15.988 1.8 14.125 1.8 12t.8-3.988q.8-1.862 2.175-3.237Q6.15 3.4 8.012 2.6 9.875 1.8 12 1.8t3.988.8q1.862.8 3.237 2.175Q20.6 6.15 21.4 8.012q.8 1.863.8 3.988t-.8 3.988q-.8 1.862-2.175 3.237Q17.85 20.6 15.988 21.4q-1.863.8-3.988.8Z"/></svg>
	</div>
	<p class="my-0" style="text-align: left; margin-left: 12px;">${alertDanger }</p>
</div>
</c:if>